package cse.bubt.edu.vehicle_parts;

import javax.swing.*;

public class AuthSystem {
    //registration
    public static class Registration {
        public Registration() {
            JFrame f = new JFrame("Staff Registration - Automotive Garage");

            JLabel title = new JLabel("Create Staff Account");
            title.setBounds(110, 10, 180, 25);

            JLabel l1 = new JLabel("User Name:");
            JTextField t1 = new JTextField();

            JLabel l2 = new JLabel("Email");
            JTextField t2 = new JTextField();

            JLabel l3 = new JLabel("Password:");
            JPasswordField p = new JPasswordField();

            JButton regBtn = new JButton("Register");
            JButton goLoginBtn = new JButton("Go to Login");

            l1.setBounds(40, 50, 90, 30);
            t1.setBounds(130, 50, 170, 30);

            l2.setBounds(40, 95, 90, 30);
            t2.setBounds(130, 95, 170, 30);

            l3.setBounds(40, 140, 90, 30);
            p.setBounds(130, 140, 170, 30);

            regBtn.setBounds(70, 190, 100, 30);
            goLoginBtn.setBounds(185, 190, 115, 30);

            f.add(title);
            f.add(l1); f.add(t1);
            f.add(l2); f.add(t2);
            f.add(l3); f.add(p);
            f.add(regBtn); f.add(goLoginBtn);

            regBtn.addActionListener(e -> {
                String u = t1.getText().trim();
                String em = t2.getText().trim();
                String pw = new String(p.getPassword());

                if (u.isEmpty() || em.isEmpty() || pw.isEmpty()) {
                    JOptionPane.showMessageDialog(f, "Username, Email and Password cannot be empty!");
                    return;
                }

                if (DatabaseManager.userExists(u)) {
                    JOptionPane.showMessageDialog(f, "This username already exists. Try another one.");
                    return;
                }

                if (DatabaseManager.register(u, em, pw)) {
                    JOptionPane.showMessageDialog(f, "Registration Successful! Now please Login.");
                    f.dispose();
                    new Login();
                } else {
                    JOptionPane.showMessageDialog(f,
                            "Registration failed because of a database error.\nCheck the console for details.");
                }
            });

            goLoginBtn.addActionListener(e -> {
                f.dispose();
                new Login();
            });

            f.setSize(370, 285);
            f.setLayout(null);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        }
    }

    //Staff login
    public static class Login {
        public Login() {
            JFrame f = new JFrame("Screen 1: Staff Login");

            JLabel l1 = new JLabel("User Name");
            JTextField t1 = new JTextField();

            JLabel l2 = new JLabel("Password");
            JPasswordField p = new JPasswordField();

            JButton b = new JButton("Login");
            JButton backReg = new JButton("Register");

            l1.setBounds(40, 30, 90, 30);
            t1.setBounds(130, 30, 160, 30);

            l2.setBounds(40, 75, 90, 30);
            p.setBounds(130, 75, 160, 30);

            b.setBounds(80, 125, 95, 30);
            backReg.setBounds(190, 125, 100, 30);

            f.add(l1); f.add(t1);
            f.add(l2); f.add(p);
            f.add(b); f.add(backReg);

            b.addActionListener(e -> {
                String inputUser = t1.getText().trim();
                String inputPass = new String(p.getPassword());

                boolean isValidSaved = DatabaseManager.login(inputUser, inputPass);
                boolean isDefaultAdmin = inputUser.equals("admin") && inputPass.equals("1234");

                if (isValidSaved || isDefaultAdmin) {
                    String loggedInName = isValidSaved ? inputUser : "Admin";
                    JOptionPane.showMessageDialog(f, "Login Successful! Welcome, " + loggedInName + "!");
                    f.dispose();
                    GarageSystemGUI.showWelcomeScreen();   // static method, no need for "new"
                } else {
                    JOptionPane.showMessageDialog(f, "Wrong Username or Password!");
                }
            });

            backReg.addActionListener(e -> {
                f.dispose();
                new Registration();
            });

            f.setSize(350, 220);
            f.setLayout(null);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        DatabaseManager.init();
        new Registration();
    }
}
