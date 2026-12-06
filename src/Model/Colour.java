package Model;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Defines the available motorcycle colours and their associated
 * prices.
 * Provides predefined colour options for motorcycle configuration
 * and price calculation.
 */
public enum Colour {
    unpainted(0),
    white(1000),
    black(1000),
    silver(1000),
    red(1000),
    green(1000),
    blue(1000),
    yellow(1000),
    orange(1000),
    ;

    private final int price;

    /**
     * Initializes a colour with its associated price.
     *
     * @param price the price of the colour
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    Colour (int price){
        this.price = price;
    }

    /**
     * Returns the price associated with the colour.
     *
     * @return the colour price
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public int getPrice() {
        return price;
    }
}
