package Model;

public enum AccessoriesList {
    Helmet(1000, "Helmet"),
    Sidebag(500, "Side bag"),
    Gloves(300, "Gloves"),
    Backprotection(1000, "Back protection"),
    Backpack(500, "Backpack"),
    Boots(1000, "Boots"),
    Jacket(1250, "Jacket"),
    Pants(1000, "Pants");

    private final int price;
    private final String name;

    AccessoriesList(int price, String name) {
        this.price = price;
        this.name = name;
    }

    public int getPrice() { return price; }
    public String getName() { return name; }
}
