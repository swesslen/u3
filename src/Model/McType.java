package Model;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Defines the available motorcycle types and their associated
 * base prices.
 * Provides predefined motorcycle types for motorcycle
 * configuration and price calculation.
 */
public enum McType {
    naked(15000),
    sport(30000),
    cruiser(35000),
    touring(45000),
    adventure(50000),
    scooter(20000),
    retro(50000);

    private final int price;

    /**
     * Initializes a motorcycle type with its base price.
     *
     * @param price the base price of the motorcycle type
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    McType(int price){
        this.price = price;
    }

    /**
     * Returns the base price of the motorcycle type.
     *
     * @return the motorcycle type price
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public int getPrice() {
        return price;
    }
}
