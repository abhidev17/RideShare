package ui;

import javax.swing.*;
import java.awt.*;
import controller.RideController;
import controller.BookingController;
import java.util.List;
import model.Ride;
import model.Booking;

public class ProviderMyTripsPanel extends JPanel {
    private RideShareMobileUI app;
    private RideController rideCtrl = new RideController();
    private BookingController bookingCtrl = new BookingController();
    private JPanel listPanel;

    public ProviderMyTripsPanel(RideShareMobileUI app) {
        this.app = app;
        setLayout(new BorderLayout());
        JLabel title = new JLabel("My Offered Rides", SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        add(new JScrollPane(listPanel), BorderLayout.CENTER);
        JButton refresh = new JButton("Refresh");
        refresh.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            refreshList();
        }});
        add(refresh, BorderLayout.SOUTH);
    }

    public void refreshList() {
        listPanel.removeAll();
        model.User u = app.getCurrentUser();
        if (u == null) { listPanel.add(new JLabel("Not logged in.")); revalidate(); repaint(); return; }
        try {
            List<Ride> rides = rideCtrl.getRidesByDriver(u.getId());
            if (rides.isEmpty()) {
                listPanel.add(new JLabel("No rides offered."));
            } else {
                for (final Ride r : rides) {
                    JPanel row = new JPanel(new BorderLayout());
                    row.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
                    row.add(new JLabel("Ride #" + r.getRideId() + " • " + r.getFromLocation() + "→" + r.getToLocation()), BorderLayout.CENTER);
                    JPanel actions = new JPanel();
                    JButton viewBookings = new JButton("View Bookings");
                    viewBookings.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
                        showBookings(r.getRideId());
                    }});
                    JButton complete = new JButton("Mark Completed");
                    complete.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
                        try { rideCtrl.markRideCompleted(r.getRideId()); JOptionPane.showMessageDialog(ProviderMyTripsPanel.this, "Marked completed"); refreshList(); } catch (Exception ex) { ex.printStackTrace(); }
                    }});
                    actions.add(viewBookings); actions.add(complete);
                    row.add(actions, BorderLayout.EAST);
                    listPanel.add(row);
                }
            }
        } catch (Exception ex) { ex.printStackTrace(); listPanel.add(new JLabel("Error: " + ex.getMessage())); }
        revalidate(); repaint();
    }

    private void showBookings(int rideId) {
        try {
            java.util.List<Booking> bookings = bookingCtrl.getBookingsByRide(rideId);
            if (bookings.isEmpty()) { JOptionPane.showMessageDialog(this, "No bookings."); return; }
            JPanel p = new JPanel(); p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
            for (final Booking b : bookings) {
                JPanel row = new JPanel(new BorderLayout());
                row.add(new JLabel("Rider: " + b.getRiderId() + " Status: " + b.getStatus()), BorderLayout.CENTER);
                JPanel acts = new JPanel();
                JButton accept = new JButton("Accept");
                JButton reject = new JButton("Reject");
                JButton complete = new JButton("Mark Completed");
                accept.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
                    try { bookingCtrl.updateBookingStatus(b.getBookingId(), "Accepted"); JOptionPane.showMessageDialog(ProviderMyTripsPanel.this, "Accepted"); } catch (Exception ex) { ex.printStackTrace(); }
                }});
                reject.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
                    try { bookingCtrl.updateBookingStatus(b.getBookingId(), "Rejected"); JOptionPane.showMessageDialog(ProviderMyTripsPanel.this, "Rejected"); } catch (Exception ex) { ex.printStackTrace(); }
                }});
                complete.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
                    try { bookingCtrl.updateBookingStatus(b.getBookingId(), "Completed"); JOptionPane.showMessageDialog(ProviderMyTripsPanel.this, "Completed"); } catch (Exception ex) { ex.printStackTrace(); }
                }});
                acts.add(accept); acts.add(reject); acts.add(complete);
                row.add(acts, BorderLayout.EAST);
                p.add(row);
            }
            JScrollPane sp = new JScrollPane(p); sp.setPreferredSize(new Dimension(600,300));
            JOptionPane.showMessageDialog(this, sp, "Bookings", JOptionPane.PLAIN_MESSAGE);
            refreshList();
        } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }
}
