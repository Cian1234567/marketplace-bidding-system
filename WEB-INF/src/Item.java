public class Item {
    private int id;
    private String name;
    private String description;
    private double price;
    private String seller;

    public Item(int id, String name, String description, double price, String seller) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.seller = seller;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public String getSeller() {
        return seller;
    }
}
