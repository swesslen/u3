package Model;

public class Motorcycle extends Products {
    private EngineSize engineSize;
    private McType type;
    private Colour primaryColour;
    private Colour secondaryColour;

    public Motorcycle() {
        super("Not specified");
        engineSize = EngineSize.cc_50;
        type = McType.naked;
        primaryColour = Colour.unpainted;
        secondaryColour = Colour.unpainted;
    }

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

    public void setEngineSize(EngineSize engineSize) {
        this.engineSize = engineSize;
    }

    public void setType(McType type) {
        this.type = type;
    }

    public void setPrimaryColour(Colour primaryColour) {
        this.primaryColour = primaryColour;
    }

    public void setSecondaryColour(Colour secondaryColour) {
        this.secondaryColour = secondaryColour;
    }

    public EngineSize getEngineSize() {
        return engineSize;
    }

    public McType getType() {
        return type;
    }

    public Colour getPrimaryColour() {
        return primaryColour;
    }

    public Colour getSecondaryColour() {
        return secondaryColour;
    }

    @Override
    public int getPrice() {
        return engineSize.getPrice()
                + type.getPrice()
                + primaryColour.getPrice()
                + secondaryColour.getPrice();
    }

    @Override
    public String toString() {
        return engineSize + ", " + type
                + ", primary: " + primaryColour
                + ", secondary: " + secondaryColour
                + ", " + getPrice() + " kr";
    }
}
