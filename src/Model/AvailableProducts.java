package Model;

public class AvailableProducts {
    private Motorcycle[] motorcycles;
    private int count;

    public AvailableProducts() {
        motorcycles = new Motorcycle[20];
        count = 0;
    }

    public void addMotorcycle(Motorcycle mc) {
        if (count < motorcycles.length) {
            motorcycles[count] = mc;
            count++;
        }
    }

    public Motorcycle getMotorcycle(int index) {
        return motorcycles[index];
    }

    public String[] getMotorcycleList() {
        String[] result = new String[count];

        for (int i = 0; i < count; i++) {
            result[i] = motorcycles[i].toString();
            
        }

        return result;
    }

}