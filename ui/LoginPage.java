package ui;

import javax.swing.*;
import java.awt.*;
import controller.AuthController;
import model.User;

public class LoginPage extends JPanel {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private RideShareMobileUI app;
    private AuthController authController = new AuthController();

    public LoginPage(RideShareMobileUI app) {
        this.app = app;
        setLayout(new BorderLayout());
        setBackground(new Color(245,245,245));

        JLabel title = new JLabel(" RideShare Login", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(0,102,204));
        title.setBorder(BorderFactory.createEmptyBorder(30,0,20,0));
        add(title, BorderLayout.NORTH);

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel userLabel = new JLabel("Username:");
        usernameField = new JTextField(15);
        JLabel passLabel = new JLabel("Password:");
        passwordField = new JPasswordField(15);

        JButton loginButton = new JButton("Login");
        JButton signupButton = new JButton("Create an Account");

        loginButton.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            login();
        }});
        signupButton.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            app.showScreen("signup_choice");
        }});

        gbc.gridx=0; gbc.gridy=0; card.add(userLabel, gbc);
        gbc.gridx=1; card.add(usernameField, gbc);
        gbc.gridy++; gbc.gridx=0; card.add(passLabel, gbc);
        gbc.gridx=1; card.add(passwordField, gbc);
        gbc.gridy++; gbc.gridx=1; card.add(loginButton, gbc);
        gbc.gridy++; card.add(signupButton, gbc);

        add(new JPanel(new GridBagLayout()){{ setBackground(new Color(245,245,245)); add(card); }}, BorderLayout.CENTER);
    }

    private void login() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        if (username.isEmpty() || password.isEmpty()) { JOptionPane.showMessageDialog(this, "Enter credentials"); return; }
        try {
            User u = authController.login(username, password);
            if (u == null) { JOptionPane.showMessageDialog(this, "Invalid credentials"); return; }
            // if driver, check application status
            if ("driver".equalsIgnoreCase(u.getRole())) {
                // need to check driver_applications.status
                controller.AdminController adminCtrl = new controller.AdminController();
                model.DriverApplication app = new dao.DriverApplicationDAO().findById(u.getId());
                if (app != null && !"approved".equalsIgnoreCase(app.getStatus())) {
                    JOptionPane.showMessageDialog(this, "Your driver application is " + app.getStatus() + ". Please wait for admin approval.");
                    return;
                }
            }
            app.setCurrentUser(u);
            JOptionPane.showMessageDialog(this, u.getRole() + " login successful!");
            if ("admin".equals(u.getRole())) app.showScreen("admin");
            else if ("driver".equals(u.getRole())) app.showScreen("providerhome");
            else app.showScreen("search");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Login error: " + ex.getMessage());
        }
    }
}
