package Model;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Manages the collection of available motorcycle accessories.
 * Responsible for storing, adding and retrieving accessories
 * and providing their information as string representations.
 */
public class AvailableAccessories {
    private Accessories[] accessories;
    private int count;

    /**
     * Initializes an empty collection of available accessories
     * with a capacity of 20 accessories.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public AvailableAccessories() {
        accessories = new Accessories[20];
        count = 0;
    }

    /**
     * Adds an accessory to the collection if storage space
     * is available.
     *
     * @param item the accessory to be added
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void addAccessories(Accessories item) {
        if (count < accessories.length) {
            accessories[count] = item;
            count++;
        }
    }

    /**
     * Returns an accessory at the specified index.
     *
     * @param index the index of the requested accessory
     * @return the accessory at the specified index
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Accessories getItem(int index) {
        return accessories[index];
    }

    /**
     * Creates an array containing string representations
     * of all available accessories.
     *
     * @return an array of available accessory descriptions
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public String[] getAccessoriesList() {
        String[] result = new String[count];

        for (int i = 0; i < count; i++) {
            result[i] = accessories[i].toString();

        }

        return result;
    }

}
