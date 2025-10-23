package ui;

import javax.swing.*;
import java.awt.*;
import controller.RideController;
import model.Ride;
import java.text.SimpleDateFormat;

public class OfferRidePanel extends JPanel {
    private RideShareMobileUI app;
    private JTextField fromField, toField, timeField, seatsField;
    private JComboBox<String> dateBox;
    private RideController rideCtrl = new RideController();

    public OfferRidePanel(RideShareMobileUI app) {
        this.app = app;
        setLayout(new GridBagLayout());
        setBackground(new Color(240,245,255));
        GridBagConstraints gbc = new GridBagConstraints(); gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        fromField = new JTextField(12);
        toField = new JTextField(12);
        timeField = new JTextField("14:00");
        seatsField = new JTextField("1");
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        dateBox = new JComboBox<String>(new String[]{ sdf.format(new java.util.Date()) });

        JButton submit = new JButton("Offer Ride");
        submit.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            submitRide();
        }});

        gbc.gridx=0; gbc.gridy=0; add(new JLabel("From:"), gbc); gbc.gridx=1; add(fromField, gbc);
        gbc.gridx=0; gbc.gridy=1; add(new JLabel("To:"), gbc); gbc.gridx=1; add(toField, gbc);
        gbc.gridx=0; gbc.gridy=2; add(new JLabel("Date:"), gbc); gbc.gridx=1; add(dateBox, gbc);
        gbc.gridx=0; gbc.gridy=3; add(new JLabel("Time:"), gbc); gbc.gridx=1; add(timeField, gbc);
        gbc.gridx=0; gbc.gridy=4; add(new JLabel("Seats:"), gbc); gbc.gridx=1; add(seatsField, gbc);
        gbc.gridx=1; gbc.gridy=5; add(submit, gbc);
    }

    private void submitRide() {
        model.User u = app.getCurrentUser();
        if (u == null) { JOptionPane.showMessageDialog(this, "Login as driver first"); return; }
        try {
            model.Ride r = new model.Ride();
            r.setDriverId(u.getId());
            r.setDriverName(u.getUsername());
            r.setFromLocation(fromField.getText().trim());
            r.setToLocation(toField.getText().trim());
            java.text.SimpleDateFormat in = new java.text.SimpleDateFormat("dd-MM-yyyy");
            java.util.Date d = in.parse((String)dateBox.getSelectedItem());
            r.setDate(new java.sql.Date(d.getTime()));
            r.setTime(timeField.getText().trim());
            r.setVehicleType("Car");
            r.setSeatsAvailable(Integer.parseInt(seatsField.getText().trim()));
            boolean ok = rideCtrl.offerRide(r);
            if (ok) { JOptionPane.showMessageDialog(this, "Ride offered!"); app.showScreen("providerhome"); }
            else JOptionPane.showMessageDialog(this, "Failed to offer ride.");
        } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }
}
