package Model;

public class AvailableProducts {
    private Products[] products;
    private int count;

    public AvailableProducts() {
        products = new Products[20];
        count = 0;
    }

    public void addMotorcycle(Motorcycle mc) {
        if (count < products.length) {
            products[count] = mc;
            count++;
        }
    }

    public Motorcycle getMotorcycle(int index) {
        int length = getMotorcycleList().length;
        Motorcycle[] motorcycles = new Motorcycle[length];

        for (int i = 0; i < length; i++) {
            if (i == index) {
                return motorcycles[index];
            }
        }
    }

    public String[] getMotorcycleList() {
        String[] result = new String[count];

        for (int i = 0; i < count; i++) {
            int index = 0;
            if(products[i].getProductIsMc()) {
                result[index] = products[i].toString();
                index++;
            }
        }

        return result;
    }

}