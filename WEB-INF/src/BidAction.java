import java.sql.*;
import java.util.*;
import org.apache.struts2.interceptor.SessionAware;

public class BidAction implements SessionAware {
    private Map<String, Object> session;
    private int itemId;
    private double amount;
    private ArrayList<Bid> bids = new ArrayList<>();

    public BidAction() {
    }

    public void setSession(Map sessionFromStruts) {
        session = sessionFromStruts;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public ArrayList<Bid> getBids() {
        return bids;
    }

    public String makeBid() throws SQLException {
        String bidder = (String) session.get("currentUser");
        if (bidder == null || itemId <= 0 || !Double.isFinite(amount) || amount <= 0) return "FAILURE";
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO bids (item_id, bidder, amount) VALUES (?, ?, ?)")) {
            ps.setInt(1, itemId);
            ps.setString(2, bidder);
            ps.setDouble(3, amount);
            ps.executeUpdate();
            return "SUCCESS";
        } catch (SQLIntegrityConstraintViolationException e) {
            return "FAILURE";
        }
    }

    public String myBids() throws SQLException {
        String bidder = (String) session.get("currentUser");
        if (bidder == null) return "FAILURE";
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement("SELECT bids.*, items.name FROM bids JOIN items ON bids.item_id = items.id WHERE bidder = ?")) {
            ps.setString(1, bidder);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    bids.add(new Bid(rs.getInt("item_id"), rs.getString("name"), rs.getString("bidder"), rs.getDouble("amount")));
                }
            }
        }
        return "SUCCESS";
    }

    public String itemBids() throws SQLException {
        try (Connection conn = DBConnection.connect();
             PreparedStatement ps = conn.prepareStatement("SELECT bids.*, items.name FROM bids JOIN items ON bids.item_id = items.id WHERE item_id = ?")) {
            ps.setInt(1, itemId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    bids.add(new Bid(rs.getInt("item_id"), rs.getString("name"), rs.getString("bidder"), rs.getDouble("amount")));
                }
            }
        }
        return "SUCCESS";
    }

}
