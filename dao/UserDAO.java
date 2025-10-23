package dao;

import model.User;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public User findByUsernameAndPassword(String username, String password) throws Exception {
        String sql = "SELECT id, username, password, role FROM users WHERE username=? AND password=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, username);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();
        try {
            if (rs.next()) {
                User u = new User();
                u.setId(rs.getString("id"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRole(rs.getString("role"));
                return u;
            }
            return null;
        } finally {
            rs.close(); ps.close(); con.close();
        }
    }

    public boolean createUser(User u) throws Exception {
        String sql = "INSERT INTO users (id, username, password, role) VALUES (?, ?, ?, ?)";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, u.getId());
        ps.setString(2, u.getUsername());
        ps.setString(3, u.getPassword());
        ps.setString(4, u.getRole());
        try {
            int r = ps.executeUpdate();
            return r > 0;
        } finally {
            ps.close(); con.close();
        }
    }
}
