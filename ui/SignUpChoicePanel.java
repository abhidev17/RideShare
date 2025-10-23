package ui;

import javax.swing.*;
import java.awt.*;

public class SignUpChoicePanel extends JPanel {
    public SignUpChoicePanel(final RideShareMobileUI ui) {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        JLabel title = new JLabel("Join Campus RideShare", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(30,0,10,0));
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);

        JButton driverBtn = new JButton("Driver");
        JButton riderBtn = new JButton("Rider");
        driverBtn.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            ui.showScreen("driver_signup");
        }});
        riderBtn.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            ui.showScreen("rider_signup");
        }});
        gbc.gridy=0; center.add(driverBtn, gbc);
        gbc.gridy=1; center.add(riderBtn, gbc);
        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(Color.WHITE);
        JButton loginLink = new JButton("Back to Login");
        loginLink.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            ui.showScreen("login");
        }});
        bottom.add(loginLink);
        add(bottom, BorderLayout.SOUTH);
    }
}
