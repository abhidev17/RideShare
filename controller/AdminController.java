package controller;

import dao.DriverApplicationDAO;
import dao.RideDAO;
import dao.UserDAO;
import model.DriverApplication;
import model.Ride;
import model.User;

import java.util.List;

public class AdminController {
    private DriverApplicationDAO appDAO = new DriverApplicationDAO();
    private RideDAO rideDAO = new RideDAO();
    private UserDAO userDAO = new UserDAO();

    public List<DriverApplication> getPendingApplications() throws Exception {
        return appDAO.findPending();
    }

    public boolean approveApplication(String id) throws Exception {
        // update driver_applications.status -> approved
        return appDAO.updateStatus(id, "approved");
    }

    public boolean rejectApplication(String id) throws Exception {
        return appDAO.updateStatus(id, "rejected");
    }

    public List<Ride> getAllRides() throws Exception {
        // we can reuse rideDAO; to get driver username join could be added, for simplicity caller will show driverName field
        return rideDAO.findByDriver("%"); // not implemented; instead use a simple SQL in view if needed
    }
}
