package Model;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Defines the available motorcycle engine sizes and their
 * associated prices.
 * Provides predefined engine displacements in cubic centimetres
 * for motorcycle configuration and price calculation.
 */
public enum EngineSize {
    cc_50(50, 1000),
    cc_125(125, 5000),
    cc_250(250, 8000),
    cc_400(400, 15000),
    cc_650(650, 25000),
    cc_800(800, 40000),
    cc_950(950, 80000);

    private final int cc;
    private final int price;

    /**
     * Initializes an engine size with its displacement and price.
     *
     * @param cc the engine displacement in cubic centimetres
     * @param price the price associated with the engine size
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    EngineSize(int cc, int price) {

        this.cc = cc;
        this.price = price;
    }

    /**
     * Returns the engine displacement.
     *
     * @return the engine displacement in cubic centimetres
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public int getCc() {
        return cc;
    }

    /**
     * Returns the price associated with the engine size.
     *
     * @return the engine size price
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public int getPrice() {
        return price;
    }

    /**
     * Returns a formatted string representing the engine displacement.
     *
     * @return the engine displacement followed by "cc"
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    @Override
    public String toString() {
        return cc + "cc";
    }
}
