package ui;

import javax.swing.*;
import java.awt.*;
import controller.AdminController;
import model.DriverApplication;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDashboardPanel extends JPanel {
    private RideShareMobileUI app;
    private AdminController adminCtrl = new AdminController();
    private JTabbedPane tabbed;

    public AdminDashboardPanel(RideShareMobileUI app) {
        this.app = app;
        setLayout(new BorderLayout());
        JLabel header = new JLabel("Admin Dashboard", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(header, BorderLayout.NORTH);

        tabbed = new JTabbedPane();
        tabbed.addTab("Applications", createApplicationsPanel());
        tabbed.addTab("All Rides", createRidesPanel());
        tabbed.addTab("Users", createUsersPanel());
        add(tabbed, BorderLayout.CENTER);

        JButton refresh = new JButton("Refresh");
        refresh.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
            refreshTabs();
        }});
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.add(refresh);
        add(footer, BorderLayout.SOUTH);
    }

    public void refreshTabs() {
        tabbed.setComponentAt(0, createApplicationsPanel());
        tabbed.setComponentAt(1, createRidesPanel());
        tabbed.setComponentAt(2, createUsersPanel());
    }

    private JPanel createApplicationsPanel() {
        JPanel p = new JPanel(new BorderLayout());
        try {
            List<DriverApplication> list = adminCtrl.getPendingApplications();
            JPanel listPanel = new JPanel();
            listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
            for (final DriverApplication app : list) {
                JPanel row = new JPanel(new BorderLayout());
                row.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
                row.add(new JLabel(app.getName() + " | " + app.getVehicleModel()), BorderLayout.CENTER);
                JPanel actions = new JPanel();
                JButton approve = new JButton("Approve");
                JButton reject = new JButton("Reject");
                approve.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
                    try { adminCtrl.approveApplication(app.getId()); JOptionPane.showMessageDialog(AdminDashboardPanel.this, "Approved"); refreshTabs(); } catch (SQLException ex) { ex.printStackTrace(); }
                }});
                reject.addActionListener(new java.awt.event.ActionListener(){ public void actionPerformed(java.awt.event.ActionEvent e){
                    try { adminCtrl.rejectApplication(app.getId()); JOptionPane.showMessageDialog(AdminDashboardPanel.this, "Rejected"); refreshTabs(); } catch (SQLException ex) { ex.printStackTrace(); }
                }});
                actions.add(approve); actions.add(reject);
                row.add(actions, BorderLayout.EAST);
                listPanel.add(row);
            }
            p.add(new JScrollPane(listPanel), BorderLayout.CENTER);
        } catch (Exception ex) {
            p.add(new JLabel("Error loading applications: " + ex.getMessage()), BorderLayout.CENTER);
            ex.printStackTrace();
        }
        return p;
    }

    private JPanel createRidesPanel() {
        JPanel p = new JPanel(new BorderLayout());
        try {
            ResultSet rs = adminCtrl.getAllRidesResultSet();
            JPanel listPanel = new JPanel();
            listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
            while (rs.next()) {
                JPanel row = new JPanel(new GridLayout(2,1));
                row.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
                String heading = "Ride #" + rs.getInt("ride_id") + " • " + rs.getString("driver_name") + " • " + rs.getString("from_location") + " → " + rs.getString("to_location");
                row.add(new JLabel(heading));
                row.add(new JLabel("Date: " + rs.getDate("date") + " Time: " + rs.getString("time") + " Seats: " + rs.getInt("seats_available") + " Status: " + rs.getString("status")));
                listPanel.add(row);
            }
            rs.getStatement().close();
            rs.close();
            p.add(new JScrollPane(listPanel), BorderLayout.CENTER);
        } catch (Exception ex) {
            p.add(new JLabel("Error loading rides: " + ex.getMessage()), BorderLayout.CENTER);
            ex.printStackTrace();
        }
        return p;
    }

    private JPanel createUsersPanel() {
        JPanel p = new JPanel(new BorderLayout());
        try {
            ResultSet rs = adminCtrl.getAllUsersResultSet();
            JPanel listPanel = new JPanel();
            listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
            while (rs.next()) {
                JPanel row = new JPanel(new GridLayout(1,4));
                row.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
                row.add(new JLabel(rs.getString("id")));
                row.add(new JLabel(rs.getString("username")));
                row.add(new JLabel(rs.getString("role")));
                listPanel.add(row);
            }
            rs.getStatement().close();
            rs.close();
            p.add(new JScrollPane(listPanel), BorderLayout.CENTER);
        } catch (Exception ex) {
            p.add(new JLabel("Error loading users: " + ex.getMessage()), BorderLayout.CENTER);
            ex.printStackTrace();
        }
        return p;
    }
}
