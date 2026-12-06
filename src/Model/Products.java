package Model;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Represents the abstract superclass for all orderable products.
 * Defines a common product type and requires subclasses to
 * implement their own pricing logic, enabling polymorphic
 * handling of different products.
 */
public abstract class Products {
    private String productType;

    /**
     * Default constructor, initializes a product with an unspecified product type.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Products() {
        this.productType = "Not specified";
    }

    /**
     * Initializes a product with the specified product type.
     *
     * @param productType the type of product
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Products(String productType) {
        this.productType = productType;
    }

    /**
     * Defines the pricing method to be implemented by subclasses.
     *
     * @return the price of the product
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public abstract int getPrice();

    /**
     * Sets the product type if valid, otherwise sets it
     * to "Not specified".
     *
     * @param productType the product type to be assigned
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void setProductType(String productType) {
        if (productType.equals("mc")) {
            this.productType = productType;
        } else if (productType.equals("accessories")) {
            this.productType = productType;
        } else {
            this.productType = "Not specified";
        }
    }

}
