public class Bid {
    private int itemId;
    private String itemName;
    private String bidder;
    private double amount;

    public Bid(int itemId, String itemName, String bidder, double amount) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.bidder = bidder;
        this.amount = amount;
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public String getBidder() {
        return bidder;
    }

    public double getAmount() {
        return amount;
    }
}
