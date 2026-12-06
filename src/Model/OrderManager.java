package Model;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Manages the current order and previously placed orders.
 * Responsible for adding products to the current order,
 * processing orders and maintaining the order history.
 */
public class OrderManager {
    private Order currentOrder;
    private Order[] orderHistory;
    private int count;

    /**
     * Initializes the order history and creates the first empty order.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public OrderManager(){
        orderHistory = new Order[100];
        count = 0;
        currentOrder = new Order(1);
    }

    /**
     * Returns the current order.
     *
     * @return the current order object
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Order getCurrentOrder() {
        return currentOrder;
    }

    /**
     * Adds a product to the current order.
     *
     * @param product the product to be added
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void addProduct(Products product){
        currentOrder.addProducts(product);
    }

    /**
     * Saves the current order to the order history and creates
     * a new empty order if the current order is not empty
     * and storage space is available.
     *
     * @return true if the order was successfully placed, otherwise false
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public boolean placeOrder(){
        if(currentOrder.isEmpty()){
            return false;
        }
        if (count >= orderHistory.length){
            return false;
        }
        orderHistory[count] = currentOrder;
        count++;

        currentOrder = new Order(count+1);
        return true;
    }

    /**
     * Retrieves an order from the order history by its index.
     *
     * @param index the index of the requested order
     * @return the requested order, or null if the index is invalid
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Order getOrder(int index){
        if ((index >= 0) && (index < count)){
            return orderHistory[index];
        }
        return null;
    }

    /**
     * Creates an array containing string representations
     * of all previously placed orders.
     *
     * @return an array of order descriptions
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public String[] getOrderHistory(){
        String[] result = new String[count];
        for (int i = 0; i < count; i++){
            result[i] = orderHistory[i].toString();
        }
        return result;
    }


}
