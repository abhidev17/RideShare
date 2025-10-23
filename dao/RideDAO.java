package dao;

import model.Ride;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RideDAO {

    public List<Ride> findByDriver(String driverId) throws Exception {
        String sql = "SELECT * FROM rides WHERE driver_id=? ORDER BY date, time";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, driverId);
        ResultSet rs = ps.executeQuery();
        List<Ride> list = new ArrayList<Ride>();
        while (rs.next()) {
            Ride r = new Ride();
            r.setRideId(rs.getInt("ride_id"));
            r.setDriverId(rs.getString("driver_id"));
            r.setDriverName(rs.getString("driver_name"));
            r.setFromLocation(rs.getString("from_location"));
            r.setToLocation(rs.getString("to_location"));
            r.setDate(rs.getDate("date"));
            r.setTime(rs.getString("time"));
            r.setVehicleType(rs.getString("vehicle_type"));
            r.setSeatsAvailable(rs.getInt("seats_available"));
            r.setStatus(rs.getString("status"));
            list.add(r);
        }
        rs.close(); ps.close(); con.close();
        return list;
    }

    public List<Ride> search(String from, String to, Date date) throws Exception {
        String sql = "SELECT * FROM rides WHERE from_location=? AND to_location=? AND date=? AND status='Open' AND seats_available>0 ORDER BY time";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, from);
        ps.setString(2, to);
        ps.setDate(3, date);
        ResultSet rs = ps.executeQuery();
        List<Ride> list = new ArrayList<Ride>();
        while (rs.next()) {
            Ride r = new Ride();
            r.setRideId(rs.getInt("ride_id"));
            r.setDriverName(rs.getString("driver_name"));
            r.setFromLocation(rs.getString("from_location"));
            r.setToLocation(rs.getString("to_location"));
            r.setDate(rs.getDate("date"));
            r.setTime(rs.getString("time"));
            r.setVehicleType(rs.getString("vehicle_type"));
            r.setSeatsAvailable(rs.getInt("seats_available"));
            r.setStatus(rs.getString("status"));
            list.add(r);
        }
        rs.close(); ps.close(); con.close();
        return list;
    }

    public boolean create(Ride r) throws Exception {
        String sql = "INSERT INTO rides (driver_id, driver_name, from_location, to_location, date, time, vehicle_type, seats_available, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, 'Open')";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, r.getDriverId());
        ps.setString(2, r.getDriverName());
        ps.setString(3, r.getFromLocation());
        ps.setString(4, r.getToLocation());
        ps.setDate(5, r.getDate());
        ps.setString(6, r.getTime());
        ps.setString(7, r.getVehicleType());
        ps.setInt(8, r.getSeatsAvailable());
        try {
            int rr = ps.executeUpdate();
            return rr > 0;
        } finally { ps.close(); con.close(); }
    }

    public boolean updateStatus(int rideId, String status) throws Exception {
        String sql = "UPDATE rides SET status=? WHERE ride_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, status);
        ps.setInt(2, rideId);
        try {
            int r = ps.executeUpdate();
            return r>0;
        } finally { ps.close(); con.close(); }
    }

    public int getSeatsForUpdate(int rideId, Connection con) throws Exception {
        String sql = "SELECT seats_available FROM rides WHERE ride_id=? FOR UPDATE";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, rideId);
        ResultSet rs = ps.executeQuery();
        try {
            if (rs.next()) return rs.getInt("seats_available");
            return -1;
        } finally { rs.close(); ps.close(); }
    }

    public boolean updateSeats(int rideId, int seats, String status) throws Exception {
        String sql = "UPDATE rides SET seats_available=?, status=? WHERE ride_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, seats);
        ps.setString(2, status);
        ps.setInt(3, rideId);
        try {
            int r = ps.executeUpdate();
            return r>0;
        } finally { ps.close(); con.close(); }
    }

    public Ride findById(int rideId) throws Exception {
        String sql = "SELECT * FROM rides WHERE ride_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, rideId);
        ResultSet rs = ps.executeQuery();
        try {
            if (rs.next()) {
                Ride r = new Ride();
                r.setRideId(rs.getInt("ride_id"));
                r.setDriverId(rs.getString("driver_id"));
                r.setDriverName(rs.getString("driver_name"));
                r.setFromLocation(rs.getString("from_location"));
                r.setToLocation(rs.getString("to_location"));
                r.setDate(rs.getDate("date"));
                r.setTime(rs.getString("time"));
                r.setVehicleType(rs.getString("vehicle_type"));
                r.setSeatsAvailable(rs.getInt("seats_available"));
                r.setStatus(rs.getString("status"));
                return r;
            }
            return null;
        } finally { rs.close(); ps.close(); con.close(); }
    }
}
