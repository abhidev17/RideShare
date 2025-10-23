package controller;

import dao.RideDAO;
import model.Ride;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class RideController {
    private RideDAO rideDAO = new RideDAO();

    public boolean offerRide(Ride r) throws SQLException {
        return rideDAO.createRide(r);
    }

    public List<Ride> getRidesByDriver(String driverId) throws SQLException {
        return rideDAO.getRidesByDriver(driverId);
    }

    public List<Ride> searchOpenRides(String from, String to, Date date) throws SQLException {
        return rideDAO.searchOpenRides(from, to, date);
    }

    public boolean markRideCompleted(int rideId) throws SQLException {
        return rideDAO.updateRideStatus(rideId, "Completed");
    }
}
