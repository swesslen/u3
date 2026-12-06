package Model;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Represents a motorcycle that can be ordered.
 * Extends the Products superclass and is responsible for
 * storing motorcycle specifications and calculating the total
 * price based on engine size, motorcycle type and colours.
 */
public class Motorcycle extends Products {
    private EngineSize engineSize;
    private McType type;
    private Colour primaryColour;
    private Colour secondaryColour;

    /**
     * Default constructor, initializes a motorcycle with default specifications.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Motorcycle() {
        super("Not specified");
        engineSize = EngineSize.cc_50;
        type = McType.naked;
        primaryColour = Colour.unpainted;
        secondaryColour = Colour.unpainted;
    }

    /**
     * Initializes a motorcycle with the specified product type
     * and motorcycle specifications.
     *
     * @param productType the type of product
     * @param engineSize the engine displacement
     * @param type the motorcycle type
     * @param primaryColour the primary colour of the motorcycle
     * @param secondaryColour the secondary colour of the motorcycle
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Motorcycle(
            String productType,
            EngineSize engineSize,
            McType type,
            Colour primaryColour,
            Colour secondaryColour
    ) {
        super(productType);
        this.engineSize = engineSize;
        this.type = type;
        this.primaryColour = primaryColour;
        this.secondaryColour = secondaryColour;
    }

    /**
     * Sets the engine size of the motorcycle.
     *
     * @param engineSize the new engine size
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void setEngineSize(EngineSize engineSize) {
        this.engineSize = engineSize;
    }

    /**
     * Sets the motorcycle type.
     *
     * @param type the new motorcycle type
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void setType(McType type) {
        this.type = type;
    }

    /**
     * Sets the primary colour of the motorcycle.
     *
     * @param primaryColour the new primary colour
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void setPrimaryColour(Colour primaryColour) {
        this.primaryColour = primaryColour;
    }

    /**
     * Sets the secondary colour of the motorcycle.
     *
     * @param secondaryColour the new secondary colour
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void setSecondaryColour(Colour secondaryColour) {
        this.secondaryColour = secondaryColour;
    }

    /**
     * Returns the engine size of the motorcycle.
     *
     * @return the engine size
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public EngineSize getEngineSize() {
        return engineSize;
    }

    /**
     * Returns the motorcycle type.
     *
     * @return the motorcycle type
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public McType getType() {
        return type;
    }

    /**
     * Returns the primary colour of the motorcycle.
     *
     * @return the primary colour
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Colour getPrimaryColour() {
        return primaryColour;
    }

    /**
     * Returns the secondary colour of the motorcycle.
     *
     * @return the secondary colour
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Colour getSecondaryColour() {
        return secondaryColour;
    }

    /**
     * Calculates the total price based on the engine size,
     * motorcycle type and both selected colours.
     *
     * @return the total price of the motorcycle
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    @Override
    public int getPrice() {
        return engineSize.getPrice()
                + type.getPrice()
                + primaryColour.getPrice()
                + secondaryColour.getPrice();
    }

    /**
     * Returns a formatted string containing the motorcycle
     * specifications and total price.
     *
     * @return the motorcycle information as a string
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    @Override
    public String toString() {
        return engineSize + ", " + type
                + ", primary: " + primaryColour
                + ", secondary: " + secondaryColour
                + ", " + getPrice() + " kr";
    }
}
