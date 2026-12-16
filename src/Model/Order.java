package Model;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Represents an order containing one or more products.
 * Responsible for storing ordered products, managing the order ID
 * and calculating the total price of the order.
 */
public class Order {
    private Products[] products;
    private int count;
    private int orderID;

    /**
     * Initializes an empty order with the specified order ID.
     *
     * @param orderID the identification number of the order
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Order(int orderID){
        this.orderID = orderID;
        products = new Products[20];
        count = 0;
    }

    /**
     * Adds a product to the order if it is not null
     * and there is available space in the array.
     *
     * @param product the product to be added
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void addProducts(Products product){
        if (product != null) {
            if (count == products.length) {
                increaseArraySize();
            }
            products[count] = product;
            count++;
        }
    }

    /**
     * Doubles the capacity of the procuct array while
     * preserving all existing products
     *
     * @author Benjamin af Forselles
     * @author Simon Wesslen
     */
    private void increaseArraySize() {
        Products[] newArray = new Products[products.length * 2];

        for (int i = 0; i < count; i++) {
            newArray[i] = products[i];
        }

        products = newArray;
    }

    /**
     * Calculates the total price of all products in the order.
     *
     * @return the total price of the order
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public int getTotalPrice(){
        int total = 0;
        for(int i = 0; i < count; i++){
            total += products[i].getPrice();
        }
        return total;
    }

    /**
     * Creates an array containing string representations
     * of all products in the order.
     *
     * @return an array of ordered product descriptions
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public String[] getProductList(){
        String[] result = new String[count];
        for(int i = 0; i < count; i++){
            result[i] = products[i].toString();
        }
        return result;
    }

    /**
     * Returns the identification number of the order.
     *
     * @return the order ID
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public int getOrderID(){
        return orderID;
    }

    /**
     * Checks whether the order contains any products.
     *
     * @return true if the order is empty, otherwise false
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public boolean isEmpty(){
        return count == 0;
    }

    /**
     * Returns a formatted string containing the order ID
     * and total price.
     *
     * @return the order information as a string
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    @Override
    public String toString(){
        return "Order: " + orderID + ", " + getTotalPrice() + " kr";
    }


}
