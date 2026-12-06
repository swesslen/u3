package Model;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Represents a motorcycle accessory that can be ordered.
 * Extends the Products superclass and is responsible for
 * storing the accessory name and price.
 */
public class Accessories extends Products {
    private int price;
    private String name;

    /**
     * Default constructor, initializes an accessory with default values.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Accessories() {
        super("item");
        this.price = 0;
        this.name = "Not available";
    }

    /**
     * Initializes an accessory with the specified price and name.
     *
     * @param productType the product type, currently unused
     * @param price the price of the accessory
     * @param name the name of the accessory
     *
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Accessories(String productType, int price, String name) {
        super("item");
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
    public int getPrice() {
        return this.price;
    }

    /**
     * Returns a formatted string containing the accessory name and price.
     *
     * @return the accessory information as a string
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    @Override
    public String toString() {
        return name + ", " + price + " kr";
    }
}
