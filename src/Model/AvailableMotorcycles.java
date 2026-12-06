package Model;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Manages the collection of available motorcycles.
 * Responsible for storing, adding and retrieving motorcycles
 * and providing their information as string representations.
 */
public class AvailableMotorcycles {
    private Motorcycle[] motorcycles;
    private int count;

    /**
     * Initializes an empty collection of available motorcycles
     * with a capacity of 20 motorcycles.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public AvailableMotorcycles() {
        motorcycles = new Motorcycle[20];
        count = 0;
    }

    /**
     * Adds a motorcycle to the collection if storage space
     * is available.
     *
     * @param mc the motorcycle to be added
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void addMotorcycle(Motorcycle mc) {
        if (count < motorcycles.length) {
            motorcycles[count] = mc;
            count++;
        }
    }

    /**
     * Returns a motorcycle at the specified index.
     *
     * @param index the index of the requested motorcycle
     * @return the motorcycle at the specified index
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Motorcycle getMotorcycle(int index) {
        return motorcycles[index];
    }

    /**
     * Creates an array containing string representations
     * of all available motorcycles.
     *
     * @return an array of available motorcycle descriptions
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public String[] getMotorcycleList() {
        String[] result = new String[count];

        for (int i = 0; i < count; i++) {
            result[i] = motorcycles[i].toString();

        }

        return result;
    }
}