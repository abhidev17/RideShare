package dao;

import model.DriverApplication;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DriverApplicationDAO {

    public List<DriverApplication> findPending() throws Exception {
        String sql = "SELECT * FROM driver_applications WHERE status='pending'";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        List<DriverApplication> list = new ArrayList<DriverApplication>();
        while (rs.next()) {
            DriverApplication da = new DriverApplication();
            da.setId(rs.getString("id"));
            da.setName(rs.getString("name"));
            da.setVehicleModel(rs.getString("vehicle_model"));
            da.setLicenseNumber(rs.getString("license_number"));
            da.setLicenseFile(rs.getString("license_file"));
            da.setStatus(rs.getString("status"));
            list.add(da);
        }
        rs.close(); ps.close(); con.close();
        return list;
    }

    public boolean updateStatus(String id, String status) throws Exception {
        String sql = "UPDATE driver_applications SET status=? WHERE id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, status);
        ps.setString(2, id);
        try {
            int r = ps.executeUpdate();
            return r > 0;
        } finally { ps.close(); con.close(); }
    }

    public DriverApplication findById(String id) throws Exception {
        String sql = "SELECT * FROM driver_applications WHERE id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, id);
        ResultSet rs = ps.executeQuery();
        try {
            if (rs.next()) {
                DriverApplication da = new DriverApplication();
                da.setId(rs.getString("id"));
                da.setName(rs.getString("name"));
                da.setVehicleModel(rs.getString("vehicle_model"));
                da.setLicenseNumber(rs.getString("license_number"));
                da.setLicenseFile(rs.getString("license_file"));
                da.setStatus(rs.getString("status"));
                return da;
            }
            return null;
        } finally { rs.close(); ps.close(); con.close(); }
    }

    public boolean create(DriverApplication da) throws Exception {
        String sql = "INSERT INTO driver_applications (id, name, vehicle_model, license_number, license_file, status) VALUES (?, ?, ?, ?, ?, 'pending')";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, da.getId());
        ps.setString(2, da.getName());
        ps.setString(3, da.getVehicleModel());
        ps.setString(4, da.getLicenseNumber());
        ps.setString(5, da.getLicenseFile());
        try {
            int r = ps.executeUpdate();
            return r > 0;
        } finally { ps.close(); con.close(); }
    }
}
