package Model;

public class AvailableAccessories {
    private Accessories[] accessories;
    private int count;

    public AvailableAccessories() {
        accessories = new Accessories[20];
        count = 0;
    }

    public void addAccessories(Accessories item) {
        if (count < accessories.length) {
            accessories[count] = item;
            count++;
        }
    }

    public Accessories getItem(int index) {
        return accessories[index];
    }

    public String[] getAccessoriesList() {
        String[] result = new String[count];

        for (int i = 0; i < count; i++) {
            result[i] = accessories[i].toString();

        }

        return result;
    }

    Accessories item1 = new Accessories(AccessoriesList.Helmet.getPrice(), AccessoriesList.Helmet.getName());
    Accessories item2 = new Accessories(AccessoriesList.Sidebag.getPrice(), AccessoriesList.Sidebag.getName());
    

}
