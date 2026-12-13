package cse.bubt.edu.vehicle_parts;

import javax.swing.*;
import java.util.List;

public class GarageSystemGUI {

    public static GarageService service;

    // 2: welcome screen
    public static void showWelcomeScreen() {
        JFrame f = new JFrame("Screen 2: Welcome");

        JLabel title = new JLabel("Welcome to our garage, how can I help you?");
        JLabel l1 = new JLabel("My name is:");
        JTextField t1 = new JTextField();

        JButton bA = new JButton("Option A: Repair Vehicle");
        JButton bB = new JButton("Option B: Repair and Change Part of Vehicle");
        JButton logoutBtn = new JButton("Logout");

        title.setBounds(80, 20, 320, 30);
        l1.setBounds(40, 70, 90, 30);
        t1.setBounds(130, 70, 270, 30);
        bA.setBounds(40, 120, 360, 35);
        bB.setBounds(40, 165, 360, 35);
        logoutBtn.setBounds(40, 215, 360, 35);

        f.add(title);
        f.add(l1); f.add(t1);
        f.add(bA); f.add(bB);
        f.add(logoutBtn);

        bA.addActionListener(e -> {
            String name = t1.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(f, "Please enter your name!");
            } else {
                service = new GarageService(name, "Repair Vehicle");
                f.dispose();
                showVehicleAndPartsScreen();
            }
        });

        bB.addActionListener(e -> {
            String name = t1.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(f, "Please enter your name!");
            } else {
                service = new GarageService(name, "Repair and Change Part of Vehicle");
                f.dispose();
                showVehicleAndPartsScreen();
            }
        });

        // logout: close this window and go back to the login page
        logoutBtn.addActionListener(e -> {
            service = null;
            f.dispose();
            new AuthSystem.Login();
        });

        f.setSize(450, 320);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // select vehicle parts
    public static void showVehicleAndPartsScreen() {
        JFrame f = new JFrame("Screen 3: Vehicle & Parts");

        JLabel info = new JLabel("Customer: " + service.getCustomerName() + " | " + service.getServiceType());
        JLabel l1 = new JLabel("Select Vehicle:");

        List<String> vehicles = VehicleParts.getAllVehicles();
        JComboBox<String> vBox = new JComboBox<>(vehicles.toArray(new String[0]));
        vBox.setSelectedIndex(-1);

        JLabel chargeLabel = new JLabel("Service Charge: 0 BDT");

        // option b parts
        JLabel l2 = new JLabel("Select Part:");
        JComboBox<String> pBox = new JComboBox<>();
        JButton addBtn = new JButton("+ Add Part");

        JLabel priceLabel = new JLabel("Normal: 0 BDT | Premium: 0 BDT");
        JRadioButton rNormal = new JRadioButton("Normal", true);
        JRadioButton rPremium = new JRadioButton("Premium");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rNormal);
        bg.add(rPremium);

        JTextArea addedArea = new JTextArea();
        addedArea.setEditable(false);
        JScrollPane sp = new JScrollPane(addedArea);

        JButton startBtn = new JButton("Start Repairing");

        info.setBounds(30, 15, 450, 25);
        l1.setBounds(30, 50, 110, 30);
        vBox.setBounds(140, 50, 300, 30);
        chargeLabel.setBounds(30, 85, 400, 25);

        l2.setBounds(30, 125, 110, 30);
        pBox.setBounds(140, 125, 190, 30);
        addBtn.setBounds(340, 125, 100, 30);

        priceLabel.setBounds(30, 160, 400, 25);
        rNormal.setBounds(30, 190, 100, 25);
        rPremium.setBounds(140, 190, 100, 25);
        sp.setBounds(30, 225, 410, 90);

        startBtn.setBounds(140, 335, 180, 35);

        // parts & start button
        l2.setVisible(false); pBox.setVisible(false); addBtn.setVisible(false);
        priceLabel.setVisible(false); rNormal.setVisible(false); rPremium.setVisible(false);
        sp.setVisible(false); startBtn.setVisible(false);

        f.add(info);
        f.add(l1); f.add(vBox); f.add(chargeLabel);
        f.add(l2); f.add(pBox); f.add(addBtn);
        f.add(priceLabel); f.add(rNormal); f.add(rPremium);
        f.add(sp); f.add(startBtn);

        // select car
        vBox.addActionListener(e -> {
            if (vBox.getSelectedItem() == null) return;
            String v = vBox.getSelectedItem().toString();
            service.setVehicle(v);
            addedArea.setText("");

            int charge = VehicleParts.getServiceCharge(v);
            chargeLabel.setText("Service Charge (" + v + "): " + charge + " BDT");

            if (service.getServiceType().equals("Repair Vehicle")) {
                startBtn.setVisible(true);
            } else {
                l2.setVisible(true); pBox.setVisible(true); addBtn.setVisible(true);
                priceLabel.setVisible(true); rNormal.setVisible(true); rPremium.setVisible(true);
                sp.setVisible(true); startBtn.setVisible(false);

                pBox.removeAllItems();
                for (String part : VehicleParts.getVehicleParts(v)) {
                    pBox.addItem(part);
                }
            }
        });


        pBox.addActionListener(e -> {
            if (vBox.getSelectedItem() == null || pBox.getSelectedItem() == null) return;
            String v = vBox.getSelectedItem().toString();
            String p = pBox.getSelectedItem().toString();

            int normal = VehicleParts.getPartPrice(v, p, "Normal");
            int premium = VehicleParts.getPartPrice(v, p, "Premium");
            priceLabel.setText("Normal: " + normal + " BDT | Premium: " + premium + " BDT");
        });


        addBtn.addActionListener(e -> {
            if (pBox.getSelectedItem() == null) return;
            String p = pBox.getSelectedItem().toString();
            String tier = rNormal.isSelected() ? "Standard" : "Premium";

            GarageService.PartItem item = service.addPart(p, tier);
            if (item != null) {
                addedArea.append(item.partName + " (" + item.tier + ") - " + item.price + " BDT\n");
                startBtn.setVisible(true);
            }
        });


        startBtn.addActionListener(e -> {
            service.startRepairing();
            f.dispose();
            showBillScreen();
        });

        f.setSize(485, 430);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    //CASH memo
    public static void showBillScreen() {
        JFrame f = new JFrame("Screen 4: Cash Memo");

        JLabel title = new JLabel("Status: Repair Completed!");
        JTextArea memo = new JTextArea(service.generateBillMemo());
        memo.setEditable(false);
        JScrollPane sp = new JScrollPane(memo);

        JButton payBtn = new JButton("Pay Bill");

        title.setBounds(150, 15, 200, 25);
        sp.setBounds(30, 50, 410, 260);
        payBtn.setBounds(165, 325, 130, 35);

        f.add(title);
        f.add(sp);
        f.add(payBtn);

        payBtn.addActionListener(e -> {
            try {
                String memoText = service.generateBillMemo();
                byte[] pdf = PdfMemo.fromText(memoText);
                java.nio.file.Files.write(java.nio.file.Path.of("Bill_" + System.currentTimeMillis() + ".pdf"), pdf);
            } catch (Exception ex) { ex.printStackTrace(); }
            f.dispose();
            showThankYouScreen();
        });

        f.setSize(485, 420);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // last thank you screen
    public static void showThankYouScreen() {
        JFrame f = new JFrame("Screen 5: Thank You");

        JLabel l1 = new JLabel("Thank you for visiting our garage, " + service.getCustomerName() + "!");
        JLabel l2 = new JLabel("Payment received successfully.");
        JButton nextBtn = new JButton("Ready for Next Customer");

        l1.setBounds(125, 40, 350, 25);
        l2.setBounds(125, 70, 250, 25);
        nextBtn.setBounds(120, 115, 210, 35);

        f.add(l1);
        f.add(l2);
        f.add(nextBtn);

        nextBtn.addActionListener(e -> {
            f.dispose();
            showWelcomeScreen();
        });

        f.setSize(460, 220);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}