package Model;

public enum AccessoriesList {
    Helmet(1000),
    Sidebag(500),
    Gloves(300),
    Backprotection(1000),
    Backpack(500),
    Boots(1000),
    Jacket(1250),
    Pants(1000);

    private final int price;

    AccessoriesList(int price) { this.price = price; }

    public int getPrice() { return price; }
}
