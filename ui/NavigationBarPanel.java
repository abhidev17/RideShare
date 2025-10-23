package ui;

import javax.swing.*;
import java.awt.*;

public class NavigationBarPanel extends JPanel {
    private JButton backBtn;
    private JButton homeBtn;
    private JButton logoutBtn;
    private RideShareMobileUI ui;

    public NavigationBarPanel(RideShareMobileUI ui) {
        this.ui = ui;
        setLayout(new FlowLayout(FlowLayout.CENTER, 25, 10));
        setBackground(new Color(52, 152, 219));
        backBtn = new JButton("Back");
        homeBtn = new JButton("Home");
        logoutBtn = new JButton("Logout");

        backBtn.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            ui.showScreen("login");
        }});

        homeBtn.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            if (ui.getCurrentUser() == null) { ui.showScreen("login"); return; }
            String role = ui.getCurrentUser().getRole();
            if ("admin".equals(role)) ui.showScreen("admin");
            else if ("driver".equals(role)) ui.showScreen("providerhome");
            else ui.showScreen("userhome"); // userhome may be search/rider screens
        }});

        logoutBtn.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            ui.setCurrentUser(null);
            JOptionPane.showMessageDialog(this, "Logged out");
            ui.showScreen("login");
        }});

        add(backBtn); add(homeBtn); add(logoutBtn);
    }

    public void update(String currentScreen) {
        boolean isLogin = "login".equals(currentScreen);
        backBtn.setVisible(!isLogin);
        homeBtn.setVisible(!isLogin);
        logoutBtn.setVisible(!isLogin && ui.getCurrentUser() != null);
    }
}
