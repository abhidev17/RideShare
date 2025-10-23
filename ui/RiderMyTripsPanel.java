package ui;

import javax.swing.*;
import java.awt.*;
import controller.BookingController;
import controller.RideController;
import java.util.List;
import model.Booking;
import model.Ride;

public class RiderMyTripsPanel extends JPanel {
    private RideShareMobileUI app;
    private BookingController bookingCtrl = new BookingController();
    private RideController rideCtrl = new RideController();
    private JPanel listPanel;

    public RiderMyTripsPanel(RideShareMobileUI app) {
        this.app = app;
        setLayout(new BorderLayout());
        JLabel title = new JLabel("My Trips", SwingConstants.CENTER);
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
        if (u == null) { listPanel.add(new JLabel("Login first")); revalidate(); repaint(); return; }
        try {
            List<Booking> bookings = bookingCtrl.getBookingsByRider(u.getId());
            if (bookings.isEmpty()) { listPanel.add(new JLabel("No active bookings")); }
            else {
                for (final Booking b : bookings) {
                    Ride r = rideCtrl.findById(b.getRideId());
                    JPanel row = new JPanel(new BorderLayout());
                    row.add(new JLabel("Ride: " + r.getFromLocation() + "→" + r.getToLocation() + " Date: " + r.getDate()), BorderLayout.CENTER);
                    JPanel acts = new JPanel();
                    JButton complete = new JButton("Mark Completed");
                    complete.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
                        try { bookingCtrl.updateBookingStatus(b.getBookingId(), "Completed"); rideCtrl.markRideCompleted(r.getRideId()); JOptionPane.showMessageDialog(RiderMyTripsPanel.this, "Marked Completed"); refreshList(); } catch (Exception ex) { ex.printStackTrace(); }
                    }});
                    JButton cancel = new JButton("Cancel");
                    cancel.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
                        try { bookingCtrl.updateBookingStatus(b.getBookingId(), "Rejected"); JOptionPane.showMessageDialog(RiderMyTripsPanel.this, "Cancelled"); refreshList(); } catch (Exception ex) { ex.printStackTrace(); }
                    }});
                    acts.add(complete); acts.add(cancel);
                    row.add(acts, BorderLayout.EAST);
                    listPanel.add(row);
                }
            }
        } catch (Exception ex) { ex.printStackTrace(); listPanel.add(new JLabel("Error: " + ex.getMessage())); }
        revalidate(); repaint();
    }
}
