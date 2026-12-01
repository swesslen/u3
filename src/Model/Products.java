package Model;

public class Products {
    private String productType;


    public Products() {
        this.productType = "Not specified";
    }

    public Products(String productType) {
        this.productType = productType;
    }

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
