package Model;

public class OrderManager {
    private Order currentOrder;
    private Order[] orderHistory;
    private int count;

    public OrderManager(){
        orderHistory = new Order[100];
        count = 0;
        currentOrder = new Order(1);
    }

    public Order getCurrentOrder() {
        return currentOrder;
    }

    public void addProduct(Products product){
        currentOrder.addProducts(product);
    }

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

    public Order getOrder(int index){
        if ((index >= 0) && (index < count)){
            return orderHistory[index];
        }
        return null;
    }

    public String[] getOrderHistory(){
        String[] result = new String[count];
        for (int i = 0; i < count; i++){
            result[i] = orderHistory[i].toString();
        }
        return result;
    }


}
