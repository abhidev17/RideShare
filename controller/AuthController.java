package controller;

import dao.DriverApplicationDAO;
import dao.UserDAO;
import model.DriverApplication;
import model.User;

public class AuthController {
    private UserDAO userDAO = new UserDAO();
    private DriverApplicationDAO appDAO = new DriverApplicationDAO();

    // returns User object if authenticated, else null. For driver, checks approval.
    public User login(String username, String password) throws Exception {
        User u = userDAO.findByUsernameAndPassword(username, password);
        if (u == null) return null;
        if ("driver".equals(u.getRole())) {
            DriverApplication da = appDAO.findById(u.getId());
            if (da == null) {
                // no application yet -> deny
                return null;
            }
            if (!"approved".equalsIgnoreCase(da.getStatus())) {
                // not approved yet -> return a special user with null (or throw)
                return u; // UI should check driver application status separately via DriverApplicationDAO
            }
        }
        return u;
    }
}
