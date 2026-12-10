import java.sql.*;
import java.util.*;
import org.apache.struts2.interceptor.SessionAware;

public class UserAction implements SessionAware {
    private Map<String, Object> session;
    private String username;
    private String password;
    private String description;
    private User profile;
    private ArrayList<User> users = new ArrayList<>();

    public UserAction() {
    }

    public void setSession(Map sessionFromStruts) {
        session = sessionFromStruts;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public User getProfile() {
        return profile;
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public String register() throws SQLException {
        if (username == null || username.trim().isEmpty() || password == null || password.isEmpty() || description == null || description.trim().isEmpty()) return "FAILURE";
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO users (username, password, description) VALUES (?, ?, ?)")) {
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, description);
            ps.executeUpdate();
            return "SUCCESS";
        } catch (SQLIntegrityConstraintViolationException e) {
            return "FAILURE";
        }
    }

    public String login() throws SQLException {
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement("SELECT username FROM users WHERE username = ? AND password = ?")) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    session.put("currentUser", rs.getString("username"));
                    return "SUCCESS";
                }
            }
        }
        return "FAILURE";
    }

    public String logout() {
        session.remove("currentUser");
        return "SUCCESS";
    }

    public String myProfile() throws SQLException {
        username = (String) session.get("currentUser");
        return viewProfile();
    }

    public String viewProfile() throws SQLException {
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement("SELECT username, description FROM users WHERE username = ?")) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    profile = new User(rs.getString("username"), rs.getString("description"));
                    return "SUCCESS";
                }
            }
        }
        return "FAILURE";
    }

    public String viewUsers() throws SQLException {
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement("SELECT username, description FROM users");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                users.add(new User(rs.getString("username"), rs.getString("description")));
            }
        }
        return "SUCCESS";
    }

}
