package ui;

import javax.swing.*;
import java.awt.*;
import controller.AuthController;
import model.User;
import model.DriverApplication;
import java.io.File;

public class DriverSignUpPanel extends JPanel {
    private JTextField idField, usernameField, vehicleField, licenseField;
    private JPasswordField passwordField;
    private JLabel fileLabel;
    private File selectedFile;

    private RideShareMobileUI app;
    private AuthController auth = new AuthController();

    public DriverSignUpPanel(RideShareMobileUI app) {
        this.app = app;
        setLayout(new BorderLayout());
        setBackground(new Color(245,245,245));
        JLabel title = new JLabel("Driver Sign Up", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        idField = new JTextField(12);
        usernameField = new JTextField(12);
        passwordField = new JPasswordField(12);
        vehicleField = new JTextField(12);
        licenseField = new JTextField(12);
        fileLabel = new JLabel("No file selected");

        JButton uploadBtn = new JButton("Upload License");
        uploadBtn.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            JFileChooser chooser = new JFileChooser();
            int res = chooser.showOpenDialog(DriverSignUpPanel.this);
            if (res == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                fileLabel.setText(selectedFile.getName());
            }
        }});

        JButton registerBtn = new JButton("Register");
        registerBtn.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            register();
        }});

        gbc.gridx=0; gbc.gridy=0; p.add(new JLabel("Admission ID:"), gbc); gbc.gridx=1; p.add(idField, gbc);
        gbc.gridx=0; gbc.gridy=1; p.add(new JLabel("Username:"), gbc); gbc.gridx=1; p.add(usernameField, gbc);
        gbc.gridx=0; gbc.gridy=2; p.add(new JLabel("Password:"), gbc); gbc.gridx=1; p.add(passwordField, gbc);
        gbc.gridx=0; gbc.gridy=3; p.add(new JLabel("Vehicle Model:"), gbc); gbc.gridx=1; p.add(vehicleField, gbc);
        gbc.gridx=0; gbc.gridy=4; p.add(new JLabel("License No:"), gbc); gbc.gridx=1; p.add(licenseField, gbc);
        gbc.gridx=0; gbc.gridy=5; p.add(uploadBtn, gbc); gbc.gridx=1; p.add(fileLabel, gbc);
        gbc.gridx=1; gbc.gridy=6; p.add(registerBtn, gbc);

        add(new JScrollPane(p), BorderLayout.CENTER);
    }

    private void register(){
        String id = idField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String vehicle = vehicleField.getText().trim();
        String license = licenseField.getText().trim();
        String licenseFilePath = selectedFile != null ? selectedFile.getAbsolutePath() : null;
        if (id.isEmpty() || username.isEmpty() || password.isEmpty() || vehicle.isEmpty() || license.isEmpty() || licenseFilePath == null) {
            JOptionPane.showMessageDialog(this, "All fields required including license file.");
            return;
        }
        try {
            User u = new User(id, username, password, "driver");
            DriverApplication app = new DriverApplication(id, username, vehicle, license, licenseFilePath, "pending");
            boolean ok = auth.registerDriver(u, app);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Registered. Wait for admin approval.");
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
