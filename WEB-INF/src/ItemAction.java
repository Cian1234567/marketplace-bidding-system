import java.sql.*;
import java.util.*;
import org.apache.struts2.interceptor.SessionAware;

public class ItemAction implements SessionAware {
    private Map<String, Object> session;
    private String name;
    private String description;
    private double price;
    private ArrayList<Item> items = new ArrayList<>();

    public ItemAction() {
    }

    public void setSession(Map sessionFromStruts) {
        session = sessionFromStruts;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public String addItem() throws SQLException {
        String seller = (String) session.get("currentUser");
        if (seller == null || name == null || name.trim().isEmpty() || description == null || description.trim().isEmpty() || !Double.isFinite(price) || price <= 0) return "FAILURE";
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO items (name, description, price, seller) VALUES (?, ?, ?, ?)")) {
            ps.setString(1, name);
            ps.setString(2, description);
            ps.setDouble(3, price);
            ps.setString(4, seller);
            ps.executeUpdate();
        }
        return "SUCCESS";
    }

    public String viewItems() throws SQLException {
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM items");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                items.add(new Item(rs.getInt("id"), rs.getString("name"), rs.getString("description"), rs.getDouble("price"), rs.getString("seller")));
            }
        }
        return "SUCCESS";
    }

}
