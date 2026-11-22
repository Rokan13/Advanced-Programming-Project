package cse.bubt.edu.vehicle_parts;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GarageSystemGUI {

    private GarageService currentService;

    // ================= SCREEN 2: WELCOME & CUSTOMER ENTRY =================
    public void showWelcomeScreen() {
        JFrame f = new JFrame("Screen 2: Welcome & Customer Entry");

        JLabel welcomeLabel = new JLabel("Welcome to our garage, how can I help you?", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        welcomeLabel.setBounds(30, 25, 420, 30);

        JLabel nameLabel = new JLabel("My name is:");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        nameLabel.setBounds(50, 75, 100, 30);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 75, 270, 30);

        JButton optionABtn = new JButton("Option A: Repair Vehicle");
        optionABtn.setBounds(50, 130, 370, 38);

        JButton optionBBtn = new JButton("Option B: Repair and Change Part of Vehicle");
        optionBBtn.setBounds(50, 180, 370, 38);

        f.add(welcomeLabel);
        f.add(nameLabel);
        f.add(nameField);
        f.add(optionABtn);
        f.add(optionBBtn);

        optionABtn.addActionListener(e -> proceedWithOption(f, nameField.getText().trim(), "Repair Vehicle"));
        optionBBtn.addActionListener(e -> proceedWithOption(f, nameField.getText().trim(), "Repair and Change Part of Vehicle"));

        f.setSize(490, 290);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    private void proceedWithOption(JFrame currentFrame, String customerName, String serviceOption) {
        if (customerName.isEmpty()) {
            JOptionPane.showMessageDialog(currentFrame, "Please enter your name first!");
            return;
        }
        // GarageService ক্লাসের অবজেক্ট তৈরি
        this.currentService = new GarageService(customerName, serviceOption);
        currentFrame.dispose();
        showVehicleAndPartsScreen();
    }

    // ================= SCREEN 3: VEHICLE & PARTS SELECTION =================
    public void showVehicleAndPartsScreen() {
        JFrame f = new JFrame("Screen 3: Vehicle & Parts Selection");

        JLabel headerLabel = new JLabel("Customer: " + currentService.getCustomerName() + "  |  Service: " + currentService.getServiceType());
        headerLabel.setFont(new Font("Arial", Font.BOLD, 13));
        headerLabel.setBounds(25, 15, 520, 25);

        JLabel vLabel = new JLabel("Select Vehicle (8 Categories):");
        vLabel.setBounds(25, 50, 200, 25);

        // VehicleParts.getAllVehicles() কল করে ৮টি গাড়ির লিস্ট আনা হচ্ছে
        List<String> vehicles = VehicleParts.getAllVehicles();
        JComboBox<String> vehicleCombo = new JComboBox<>(vehicles.toArray(new String[0]));
        vehicleCombo.setSelectedIndex(-1);
        vehicleCombo.setBounds(220, 50, 300, 28);

        JLabel serviceChargeLabel = new JLabel("General Service Charge: Please select a vehicle");
        serviceChargeLabel.setFont(new Font("Arial", Font.BOLD, 13));
        serviceChargeLabel.setForeground(new Color(0, 102, 204));
        serviceChargeLabel.setBounds(25, 90, 500, 25);

        // পার্টস সিলেকশন প্যানেল (Option B এর জন্য)
        JPanel partsPanel = new JPanel(null);
        partsPanel.setBorder(BorderFactory.createTitledBorder("Select Parts & Tier (Normal / Premium)"));
        partsPanel.setBounds(25, 125, 500, 230);
        partsPanel.setVisible(false);

        JLabel pLabel = new JLabel("Select Part:");
        pLabel.setBounds(15, 25, 85, 25);
        JComboBox<String> partCombo = new JComboBox<>();
        partCombo.setBounds(100, 25, 260, 28);

        JLabel priceInfoLabel = new JLabel("Price -> Normal (Standard): 0 BDT  |  Premium: 0 BDT");
        priceInfoLabel.setFont(new Font("Arial", Font.BOLD, 12));
        priceInfoLabel.setForeground(new Color(0, 128, 0));
        priceInfoLabel.setBounds(15, 60, 470, 25);

        JRadioButton normalRadio = new JRadioButton("Normal (Standard)", true);
        normalRadio.setBounds(15, 90, 150, 25);
        JRadioButton premiumRadio = new JRadioButton("Premium");
        premiumRadio.setBounds(175, 90, 110, 25);
        ButtonGroup tierGroup = new ButtonGroup();
        tierGroup.add(normalRadio);
        tierGroup.add(premiumRadio);

        JButton addPartBtn = new JButton("+ Add Part");
        addPartBtn.setBounds(370, 25, 115, 28);

        DefaultListModel<String> addedListModel = new DefaultListModel<>();
        JList<String> addedList = new JList<>(addedListModel);
        JScrollPane scrollPane = new JScrollPane(addedList);
        scrollPane.setBounds(15, 122, 470, 92);

        partsPanel.add(pLabel);
        partsPanel.add(partCombo);
        partsPanel.add(priceInfoLabel);
        partsPanel.add(normalRadio);
        partsPanel.add(premiumRadio);
        partsPanel.add(addPartBtn);
        partsPanel.add(scrollPane);

        // Start Repairing বাটন (শুরুতে লুকানো থাকবে)
        JButton startRepairBtn = new JButton("Start Repairing");
        startRepairBtn.setFont(new Font("Arial", Font.BOLD, 14));
        startRepairBtn.setBackground(new Color(40, 167, 69));
        startRepairBtn.setForeground(Color.WHITE);
        startRepairBtn.setBounds(170, 375, 210, 40);
        startRepairBtn.setVisible(false);

        f.add(headerLabel);
        f.add(vLabel);
        f.add(vehicleCombo);
        f.add(serviceChargeLabel);
        f.add(partsPanel);
        f.add(startRepairBtn);

        // গাড়ি সিলেক্ট হলে কী ঘটবে
        vehicleCombo.addActionListener(e -> {
            if (vehicleCombo.getSelectedItem() == null) return;
            String selectedVehicle = vehicleCombo.getSelectedItem().toString();

            // GarageService-এ গাড়ি সেট করা হচ্ছে
            currentService.setVehicle(selectedVehicle);
            addedListModel.clear();

            // VehicleParts.getServiceCharge() কল করে চার্জ দেখানো হচ্ছে
            int charge = VehicleParts.getServiceCharge(selectedVehicle);
            serviceChargeLabel.setText("General Service Charge (" + selectedVehicle + "): " + charge + " BDT");

            if (currentService.getServiceType().equals("Repair Vehicle")) {
                // Option A: সাথে সাথে Start Repairing বাটন ভেসে উঠবে
                partsPanel.setVisible(false);
                startRepairBtn.setVisible(true);
            } else {
                // Option B: ওই গাড়ির সব পার্টস লোড হবে, পার্টস অ্যাড করলে Start Repairing ভেসে উঠবে
                partsPanel.setVisible(true);
                startRepairBtn.setVisible(false);
                partCombo.removeAllItems();

                List<String> parts = VehicleParts.getVehicleParts(selectedVehicle);
                for (String pName : parts) {
                    partCombo.addItem(pName);
                }
            }
        });

        // পার্টস সিলেক্ট করলে পাশে Normal ও Premium দাম দেখানো হবে
        partCombo.addActionListener(e -> {
            if (vehicleCombo.getSelectedItem() == null || partCombo.getSelectedItem() == null) return;
            String selectedVehicle = vehicleCombo.getSelectedItem().toString();
            String selectedPart = partCombo.getSelectedItem().toString();

            int normalPrice = VehicleParts.getPartPrice(selectedVehicle, selectedPart, "Standard");
            int premiumPrice = VehicleParts.getPartPrice(selectedVehicle, selectedPart, "Premium");

            priceInfoLabel.setText("Price -> Normal (Standard): " + normalPrice + " BDT  |  Premium: " + premiumPrice + " BDT");
        });

        // + Add Part বাটনে ক্লিক করলে পার্টস অ্যাড হবে এবং Start Repairing বাটন ভেসে উঠবে
        addPartBtn.addActionListener(e -> {
            if (partCombo.getSelectedItem() == null) return;
            String selectedPart = partCombo.getSelectedItem().toString();
            String tier = normalRadio.isSelected() ? "Standard" : "Premium";

            // GarageService.addPart() কল করা হচ্ছে
            GarageService.PartItem addedItem = currentService.addPart(selectedPart, tier);
            if (addedItem != null) {
                addedListModel.addElement(addedItem.partName + " [" + addedItem.tier + "] - " + addedItem.price + " BDT");
                startRepairBtn.setVisible(true);
            }
        });

        // Start Repairing বাটনে ক্লিক করলে রিপেয়ার সম্পন্ন হয়ে Screen 4 (Cash Memo) ওপেন হবে
        startRepairBtn.addActionListener(e -> {
            currentService.startRepairing();
            f.dispose();
            showBillScreen();
        });

        f.setSize(565, 480);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // ================= SCREEN 4: REPAIRING DONE & CASH MEMO =================
    public void showBillScreen() {
        JFrame f = new JFrame("Screen 4: Repairing Done & Cash Memo");

        JLabel statusLabel = new JLabel("Status: Repair Completed!", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        statusLabel.setForeground(new Color(0, 128, 0));
        statusLabel.setBounds(30, 15, 460, 25);

        JTextArea memoArea = new JTextArea();
        memoArea.setEditable(false);
        memoArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        // GarageService.generateBillMemo() কল করে সম্পূর্ণ ক্যাশ মেমো টেক্সট আনা হচ্ছে
        memoArea.setText(currentService.generateBillMemo());

        JScrollPane scrollPane = new JScrollPane(memoArea);
        scrollPane.setBounds(30, 50, 460, 300);

        JButton payBillBtn = new JButton("Pay Bill");
        payBillBtn.setFont(new Font("Arial", Font.BOLD, 14));
        payBillBtn.setBackground(new Color(0, 123, 255));
        payBillBtn.setForeground(Color.WHITE);
        payBillBtn.setBounds(180, 365, 160, 38);

        f.add(statusLabel);
        f.add(scrollPane);
        f.add(payBillBtn);

        payBillBtn.addActionListener(e -> {
            f.dispose();
            showThankYouScreen();
        });

        f.setSize(535, 465);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }

    // ================= SCREEN 5: THANK YOU & NEXT CUSTOMER =================
    public void showThankYouScreen() {
        JFrame f = new JFrame("Screen 5: Thank You");

        JLabel thankLabel = new JLabel("Thank you for visiting our garage, " + currentService.getCustomerName() + "!", SwingConstants.CENTER);
        thankLabel.setFont(new Font("Arial", Font.BOLD, 15));
        thankLabel.setBounds(20, 45, 440, 30);

        JLabel subLabel = new JLabel("Your payment has been received successfully.", SwingConstants.CENTER);
        subLabel.setBounds(20, 80, 440, 25);

        JButton nextCustomerBtn = new JButton("Ready for Next Customer");
        nextCustomerBtn.setFont(new Font("Arial", Font.BOLD, 13));
        nextCustomerBtn.setBounds(135, 130, 210, 38);

        f.add(thankLabel);
        f.add(subLabel);
        f.add(nextCustomerBtn);

        nextCustomerBtn.addActionListener(e -> {
            f.dispose();
            // আবার Screen 2-তে ফিরে যাবে
            showWelcomeScreen();
        });

        f.setSize(490, 240);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}