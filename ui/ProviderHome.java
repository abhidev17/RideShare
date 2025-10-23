package ui;

import javax.swing.*;
import java.awt.*;

public class ProviderHome extends JPanel {
    public ProviderHome(final RideShareMobileUI ui) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(40,40,40,40));
        setBackground(new Color(245,248,255));

        JLabel title = new JLabel("Driver Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);
        add(Box.createVerticalStrut(30));

        JButton offer = new JButton("Offer a Ride");
        JButton trips = new JButton("My Trips");
        offer.setAlignmentX(Component.CENTER_ALIGNMENT);
        trips.setAlignmentX(Component.CENTER_ALIGNMENT);
        offer.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            ui.showScreen("offer");
        }});
        trips.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            ui.showScreen("provider_trips");
        }});
        add(offer); add(Box.createVerticalStrut(12)); add(trips);
    }
}
