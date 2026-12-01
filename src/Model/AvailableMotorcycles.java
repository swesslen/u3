package Model;

public class AvailableMotorcycles {
    private Motorcycle[] motorcycles;
    private int count;

    public AvailableMotorcycles() {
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

    Motorcycle standardMc1 = new Motorcycle(
            "mc",
            EngineSize.cc_650,
            McType.touring,
            Colour.yellow,
            Colour.yellow
    );

    Motorcycle standardMc2 = new Motorcycle(
            "mc",
            EngineSize.cc_50,
            McType.scooter,
            Colour.blue,
            Colour.white
    );

    Motorcycle standardMc3 = new Motorcycle(
            "mc",
            EngineSize.cc_950,
            McType.sport,
            Colour.red,
            Colour.red
    );

    Motorcycle standardMc4 = new Motorcycle(
            "mc",
            EngineSize.cc_400,
            McType.naked,
            Colour.unpainted,
            Colour.black
    );

}