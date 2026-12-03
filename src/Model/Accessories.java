package Model;

public class Accessories extends Products {
    private int price;
    private String name;

    public Accessories() {
        super("item");
        this.price = 0;
        this.name = "Not available";
    }

    public Accessories(String productType, int price, String name) {
        super("item");
        this.price = price;
        this.name = name;
    }

    public int getPrice() {
        return this.price;
    }

    @Override
    public String toString() {
        return name + ", " + price + " kr";
    }
}
