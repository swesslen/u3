package Model;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Defines the available motorcycle accessories and their
 * associated names and prices.
 * Provides a predefined selection of accessories for the application.
 */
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

    /**
     * Initializes an accessory with its price and name.
     *
     * @param price the price of the accessory
     * @param name the name of the accessory
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    AccessoriesList(int price, String name) {
        this.price = price;
        this.name = name;
    }

    /**
     * Returns the price of the accessory.
     *
     * @return the accessory price
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public int getPrice() { return price; }

    /**
     * Returns the name of the accessory.
     *
     * @return the accessory name
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public String getName() { return name; }
}
