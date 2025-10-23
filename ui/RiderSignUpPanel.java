package ui;

import javax.swing.*;
import java.awt.*;
import controller.AuthController;
import model.User;

public class RiderSignUpPanel extends JPanel {
    private JTextField idField, usernameField;
    private JPasswordField passwordField, cpasswordField;
    private RideShareMobileUI app;
    private AuthController auth = new AuthController();

    public RiderSignUpPanel(RideShareMobileUI app) {
        this.app = app;
        setLayout(new BorderLayout());
        setBackground(new Color(245,247,250));
        JLabel title = new JLabel("Create Rider Account", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints(); gbc.insets = new Insets(6,6,6,6);
        idField = new JTextField(10);
        usernameField = new JTextField(12);
        passwordField = new JPasswordField(12);
        cpasswordField = new JPasswordField(12);
        JButton registerBtn = new JButton("Create Account");
        registerBtn.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            register();
        }});

        gbc.gridx=0; gbc.gridy=0; p.add(new JLabel("Admission ID:"), gbc); gbc.gridx=1; p.add(idField, gbc);
        gbc.gridx=0; gbc.gridy=1; p.add(new JLabel("Username:"), gbc); gbc.gridx=1; p.add(usernameField, gbc);
        gbc.gridx=0; gbc.gridy=2; p.add(new JLabel("Password:"), gbc); gbc.gridx=1; p.add(passwordField, gbc);
        gbc.gridx=0; gbc.gridy=3; p.add(new JLabel("Confirm Password:"), gbc); gbc.gridx=1; p.add(cpasswordField, gbc);
        gbc.gridx=1; gbc.gridy=4; p.add(registerBtn, gbc);

        add(p, BorderLayout.CENTER);
    }

    private void register() {
        String id = idField.getText().trim();
        String username = usernameField.getText().trim();
        String pw = new String(passwordField.getPassword()).trim();
        String cpw = new String(cpasswordField.getPassword()).trim();
        if (id.isEmpty() || username.isEmpty() || pw.isEmpty() || cpw.isEmpty()) { JOptionPane.showMessageDialog(this, "All fields required"); return; }
        if (!pw.equals(cpw)) { JOptionPane.showMessageDialog(this, "Passwords do not match"); return; }
        try {
            User u = new User(id, username, pw, "rider");
            boolean ok = auth.registerRider(u);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Account created, please login.");
                app.showScreen("login");
            } else {
                JOptionPane.showMessageDialog(this, "Registration failed.");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}

