package ui;

import javax.swing.*;
import java.awt.*;
import controller.RideController;
import controller.BookingController;
import java.text.SimpleDateFormat;
import java.util.List;
import model.Ride;

public class SearchPanel extends JPanel {
    private RideShareMobileUI app;
    private JTextField fromField;
    private JComboBox<String> toBox;
    private JComboBox<String> dateBox;
    private RideController rideCtrl = new RideController();
    private BookingController bookingCtrl = new BookingController();

    public SearchPanel(RideShareMobileUI app) {
        this.app = app;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(30,30,30,30));
        fromField = new JTextField("St. Joseph's College");
        toBox = new JComboBox<String>(new String[]{"Pala KSRTC","Bharananganam","Pravithanam","Kottayam RS"});
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        dateBox = new JComboBox<String>(new String[]{ sdf.format(new java.util.Date()) });
        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            search();
        }});
        add(new JLabel("From")); add(fromField);
        add(new JLabel("To")); add(toBox);
        add(new JLabel("Date")); add(dateBox);
        add(searchBtn);
    }

    private void search() {
        try {
            String from = fromField.getText().trim();
            String to = (String)toBox.getSelectedItem();
            SimpleDateFormat in = new SimpleDateFormat("dd-MM-yyyy");
            java.util.Date d = in.parse((String)dateBox.getSelectedItem());
            java.sql.Date sqlDate = new java.sql.Date(d.getTime());
            List<Ride> rides = rideCtrl.searchOpenRides(from, to, sqlDate);
            if (rides.isEmpty()) { JOptionPane.showMessageDialog(this, "No rides found"); return; }
            JPanel p = new JPanel(); p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
            for (final Ride r : rides) {
                JPanel row = new JPanel(new BorderLayout());
                row.add(new JLabel(r.getDriverName() + " • " + r.getFromLocation() + "→" + r.getToLocation() + " • " + r.getDate() + " " + r.getTime()), BorderLayout.CENTER);
                JButton join = new JButton("Join");
                join.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
                    joinRide(r.getRideId());
                }});
                row.add(join, BorderLayout.EAST);
                p.add(row);
            }
            JScrollPane sp = new JScrollPane(p); sp.setPreferredSize(new Dimension(600,300));
            JOptionPane.showMessageDialog(this, sp, "Results", JOptionPane.PLAIN_MESSAGE);
        } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }

    private void joinRide(int rideId) {
        model.User u = app.getCurrentUser();
        if (u == null || !"rider".equalsIgnoreCase(u.getRole())) { JOptionPane.showMessageDialog(this, "Login as rider to join"); return; }
        try {
            boolean ok = bookingCtrl.joinRide(rideId, u.getId());
            if (ok) { JOptionPane.showMessageDialog(this, "Joined ride"); app.showScreen("rider_trips"); }
            else JOptionPane.showMessageDialog(this, "Failed to join");
        } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }
}
