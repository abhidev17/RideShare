package ui;

import javax.swing.*;
import java.awt.*;
import controller.AuthController;
import model.User;

public class RideShareMobileUI extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private NavigationBarPanel navBar;

    // controllers
    private AuthController authController = new AuthController();

    // current logged user
    private User currentUser;

    // views
    private LoginPage loginPage;
    private SignUpChoicePanel signUpChoicePanel;
    private DriverSignUpPanel driverSignUpPanel;
    private RiderSignUpPanel riderSignUpPanel;
    private AdminDashboardPanel adminDashboardPanel;
    private ProviderHome providerHome;
    private OfferRidePanel offerRidePanel;
    private ProviderMyTripsPanel providerTripsPanel;
    private SearchPanel searchPanel;
    private RiderMyTripsPanel riderTripsPanel;

    public RideShareMobileUI() {
        setTitle("Campus RideShare");
        setSize(420, 720);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // instantiate views (pass this for navigation)
        loginPage = new LoginPage(this);
        signUpChoicePanel = new SignUpChoicePanel(this);
        driverSignUpPanel = new DriverSignUpPanel(this);
        riderSignUpPanel = new RiderSignUpPanel(this);
        adminDashboardPanel = new AdminDashboardPanel(this);
        providerHome = new ProviderHome(this);
        offerRidePanel = new OfferRidePanel(this);
        providerTripsPanel = new ProviderMyTripsPanel(this);
        searchPanel = new SearchPanel(this);
        riderTripsPanel = new RiderMyTripsPanel(this);

        mainPanel.add(loginPage, "login");
        mainPanel.add(signUpChoicePanel, "signup_choice");
        mainPanel.add(driverSignUpPanel, "driver_signup");
        mainPanel.add(riderSignUpPanel, "rider_signup");
        mainPanel.add(adminDashboardPanel, "admin");
        mainPanel.add(providerHome, "providerhome");
        mainPanel.add(offerRidePanel, "offer");
        mainPanel.add(providerTripsPanel, "provider_trips");
        mainPanel.add(searchPanel, "search");
        mainPanel.add(riderTripsPanel, "rider_trips");

        navBar = new NavigationBarPanel(this);
        add(mainPanel, BorderLayout.CENTER);
        add(navBar, BorderLayout.SOUTH);

        showScreen("login");
    }

    public void showScreen(String name) {
        if ("provider_trips".equals(name)) providerTripsPanel.refreshList();
        if ("rider_trips".equals(name)) riderTripsPanel.refreshList();
        if ("admin".equals(name)) adminDashboardPanel.refreshTabs();
        cardLayout.show(mainPanel, name);
        navBar.update(name);
    }

    public void setCurrentUser(User u) {
        this.currentUser = u;
    }

    public User getCurrentUser() { return currentUser; }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable(){
            public void run() {
                new RideShareMobileUI().setVisible(true);
            }
        });
    }
}
