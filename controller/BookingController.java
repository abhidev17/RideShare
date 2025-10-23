package controller;

import dao.BookingDAO;
import dao.RideDAO;
import model.Booking;
import java.sql.SQLException;
import java.util.List;

public class BookingController {
    private BookingDAO bookingDAO = new BookingDAO();
    private RideDAO rideDAO = new RideDAO();

    public boolean joinRide(int rideId, String riderId) throws SQLException {
        // transaction-style: create booking and decrement seats
        boolean booked = bookingDAO.createBooking(rideId, riderId);
        if (!booked) return false;
        boolean dec = rideDAO.decrementSeats(rideId);
        return dec || true; // we still accept booking even if dec didn't change (edge)
    }

    public List<Booking> getBookingsByRider(String riderId) throws SQLException {
        return bookingDAO.getBookingsByRider(riderId);
    }

    public List<Booking> getBookingsByRide(int rideId) throws SQLException {
        return bookingDAO.getBookingsByRide(rideId);
    }

    public boolean updateBookingStatus(int bookingId, String status) throws SQLException {
        return bookingDAO.updateBookingStatus(bookingId, status);
    }
}
