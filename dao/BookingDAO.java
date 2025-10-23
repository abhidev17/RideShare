package dao;

import model.Booking;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public boolean create(int rideId, String riderId) throws Exception {
        String sql = "INSERT INTO ride_bookings (ride_id, rider_id, status) VALUES (?, ?, 'Accepted')";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, rideId);
        ps.setString(2, riderId);
        try {
            int r = ps.executeUpdate();
            return r > 0;
        } finally { ps.close(); con.close(); }
    }

    public List<Booking> findByRider(String riderId) throws Exception {
        String sql = "SELECT * FROM ride_bookings WHERE rider_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, riderId);
        ResultSet rs = ps.executeQuery();
        List<Booking> list = new ArrayList<Booking>();
        while (rs.next()) {
            Booking b = new Booking();
            b.setBookingId(rs.getInt("booking_id"));
            b.setRideId(rs.getInt("ride_id"));
            b.setRiderId(rs.getString("rider_id"));
            b.setStatus(rs.getString("status"));
            list.add(b);
        }
        rs.close(); ps.close(); con.close();
        return list;
    }

    public List<Booking> findByRide(int rideId) throws Exception {
        String sql = "SELECT * FROM ride_bookings WHERE ride_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, rideId);
        ResultSet rs = ps.executeQuery();
        List<Booking> list = new ArrayList<Booking>();
        while (rs.next()) {
            Booking b = new Booking();
            b.setBookingId(rs.getInt("booking_id"));
            b.setRideId(rs.getInt("ride_id"));
            b.setRiderId(rs.getString("rider_id"));
            b.setStatus(rs.getString("status"));
            list.add(b);
        }
        rs.close(); ps.close(); con.close();
        return list;
    }

    public boolean updateStatus(int bookingId, String status) throws Exception {
        String sql = "UPDATE ride_bookings SET status=? WHERE booking_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, status);
        ps.setInt(2, bookingId);
        try {
            int r = ps.executeUpdate();
            return r>0;
        } finally { ps.close(); con.close(); }
    }
}
