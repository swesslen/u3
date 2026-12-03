package Model;

public class Order {
    private Products[] products;
    private int count;
    private int orderID;

    public Order(int orderID){
        this.orderID = orderID;
        products = new Products[20];
        count = 0;
    }

    public void addProducts(Products product){
        if ((product != null) && (count < products.length)) {
            products[count] = product;
            count++;
        }
    }

    public int getTotalPrice(){
        int total = 0;
        for(int i = 0; i < count; i++){
            total += products[i].getPrice();
        }
        return total;
    }

    public String[] getProductList(){
        String[] result = new String[count];
        for(int i = 0; i < count; i++){
            result[i] = products[i].toString();
        }
        return result;
    }

    public int getOrderID(){
        return orderID;
    }

    public boolean isEmpty(){
        return count == 0;
    }

    @Override
    public String toString(){
        return "Order: " + orderID + ", " + getTotalPrice() + " kr";
    }


}
