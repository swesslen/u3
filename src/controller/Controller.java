
package controller;

//only imports what is strictly necessary from view-package
import Model.*;
import view.CustomBikeFrame;
import view.MainFrame;
import view.ButtonType;

/**
 * @author Benjamin Af Forselles
 * @author Simon Wesslen
 * Acts as the controller in the MVC architecture and manages
 * communication between the model and the view.
 * Responsible for handling user interactions, managing orders,
 * available products and updating the graphical user interface.
 */
public class Controller {
    private MainFrame view;
    private CustomBikeFrame newBikeType;
    private ButtonType currentLeftMenu = ButtonType.NoChoice;
    private AvailableMotorcycles availableMotorcycles;
    private AvailableAccessories availableAccessories;
    private OrderManager orderManager;

    /**
     * Initializes the model and view components, loads standard
     * products and configures the initial state of the GUI.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public Controller() {
        availableMotorcycles = new AvailableMotorcycles();
        availableAccessories = new AvailableAccessories();
        orderManager = new OrderManager();
        view = new MainFrame(1000, 500, this);
        // loadStringTestValues(); //for test purposes - remove when not needed more
        addStandardItems();
        view.enableAllButtons();
        view.disableAddMenuButton();
        view.disableViewSelectedOrderButton();
    }

    /**
     * Handles button interactions and calls the corresponding method.
     *
     * @param button the type of button pressed by the user
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void buttonPressed(ButtonType button){

        switch (button) {
            case Add:
                addItemToOrder(view.getSelectionLeftPanel());
                break;

            case Motorcycles:
                setToMotorcycleMenu();
                break;

            case Accessories:
                setToAccessoriesMenu();
                break;

            case CustomMotorcycle:
                addNewMotorcycle();
                break;

            case OrderHistory:
                setToOrderHistoryMenu();
                break;

            case Order:
                placeOrder();
                break;

            case ViewOrder:
                viewSelectedOrder(view.getSelectionLeftPanel());
                break;
        }
    }

    /**
     * Updates the right panel with the products and information
     * of the current order.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    private void updateCurrentOrder(){
        Order order = orderManager.getCurrentOrder();
        view.populateRightPanel(order.getProductList());
        view.setTextCostLabelRightPanel("Total Cost: " + order.getTotalPrice() + " kr");
    }

    /**
     * Adds the selected product to the current order
     * based on the active menu.
     *
     * @param selectionIndex the index of the selected product
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void addItemToOrder(int selectionIndex) {
        if (selectionIndex == -1){
            return;
        }
        switch (currentLeftMenu){
            case Motorcycles:
                orderManager.addProduct(availableMotorcycles.getMotorcycle(selectionIndex));
                updateCurrentOrder();
                break;

            case Accessories:
                orderManager.addProduct(availableAccessories.getItem(selectionIndex));
                updateCurrentOrder();
                break;

            default:
                updateCurrentOrder();
                return;
        }
        updateCurrentOrder();
    }

    /**
     * Displays the products, total price and ID of a selected
     * order from the order history.
     *
     * @param selectionIndex the index of the selected order
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void viewSelectedOrder(int selectionIndex){
        if (currentLeftMenu != ButtonType.OrderHistory){
            return;
        }
        Order order = orderManager.getOrder(selectionIndex);
        if (order != null){
            view.populateRightPanel(order.getProductList());
            view.setTextCostLabelRightPanel("Total Cost: " + order.getTotalPrice() + " kr");
            view.setTextTitleLabelRightPanel("Order " + order.getOrderID());
        }

    }

    /**
     * Displays available motorcycles and updates the GUI
     * for motorcycle selection.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void setToMotorcycleMenu() {
        currentLeftMenu = ButtonType.Motorcycles;
        view.populateLeftPanel(availableMotorcycles.getMotorcycleList());
        updateCurrentOrder();
        //view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        view.enableAllButtons();
        view.disableMotorcycleMenuButton();
        view.disableViewSelectedOrderButton();
    }

    /**
     * Displays available accessories and updates the GUI
     * for accessory selection.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void setToAccessoriesMenu() {
        currentLeftMenu = ButtonType.Accessories;
        view.populateLeftPanel(availableAccessories.getAccessoriesList());
        updateCurrentOrder();
        //view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        view.enableAllButtons();
        view.disablePerUnitItemMenuButton();
        view.disableViewSelectedOrderButton();
    }

    /**
     * Displays the order history and configures the GUI
     * for viewing previous orders.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void setToOrderHistoryMenu() {
        currentLeftMenu = ButtonType.OrderHistory;
        view.clearRightPanel();
        view.populateLeftPanel(orderManager.getOrderHistory());

        view.populateRightPanel(new String[0]);
        view.setTextCostLabelRightPanel("");
        view.setTextTitleLabelRightPanel("Order History: ");

        view.enableAllButtons();
        view.disableAddMenuButton();
        view.disableOrderButton();
    }

    /**
     * Opens the window for creating a custom motorcycle.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void addNewMotorcycle() {
        newBikeType = new CustomBikeFrame(this);
        //For grade VG: Add more code to save the new motorcycle and update menu.
        view.enableAllButtons();
    }

    /**
     * Attempts to place the current order and updates
     * the GUI if successful.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void placeOrder() {
        if (orderManager.placeOrder()){
            updateCurrentOrder();
        }
    }

    /**
     * Converts the available engine sizes into strings for the GUI.
     *
     * @return an array of available engine sizes
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public String[] getEngineSizes(){
        EngineSize[] sizes = EngineSize.values();
        String[] result = new String[sizes.length];

        for (int i = 0; i < sizes.length; i++){
            result[i] = sizes[i].toString();
        }
        return result;
    }

    /**
     * Converts the available motorcycle types into strings for the GUI.
     *
     * @return an array of available motorcycle types
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public String[] getMcType(){
        McType[] types = McType.values();
        String[] result = new String[types.length];

        for (int i = 0; i < types.length; i++){
            result[i] = types[i].toString();
        }
        return result;
    }

    /**
     * Converts the available colours into strings for the GUI.
     *
     * @return an array of available colours
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public String[] getColour(){
        Colour[] colours = Colour.values();
        String[] result = new String[colours.length];

        for (int i = 0; i < colours.length; i++){
            result[i] = colours[i].toString();
        }
        return result;
    }

    /**
     * Creates a custom motorcycle from the selected specifications,
     * adds it to the available motorcycles and updates the menu.
     *
     * @param productType the product type, currently unused
     * @param engineSize the selected engine displacement
     * @param type the selected motorcycle type
     * @param primaryColour the selected primary colour
     * @param secondaryColour the selected secondary colour
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void createMotorcycle(String productType,
                                 String engineSize,
                                 String type,
                                 String primaryColour,
                                 String secondaryColour){
        Motorcycle mc = new Motorcycle(
                "mc",
                EngineSize.valueOf("cc_" + engineSize.replace("cc", "")),
                McType.valueOf(type),
                Colour.valueOf(primaryColour),
                Colour.valueOf(secondaryColour)
        );

        availableMotorcycles.addMotorcycle(mc);

        setToMotorcycleMenu();

    }

    /**
     * Creates and registers the predefined motorcycles
     * and accessories available when the application starts.
     * @author Benjamin Af Forselles
     * @author Simon Wesslen
     */
    public void addStandardItems() {

        Motorcycle standardMc1 = new Motorcycle(
                "mc",
                EngineSize.cc_650,
                McType.touring,
                Colour.yellow,
                Colour.yellow
        );
        availableMotorcycles.addMotorcycle(standardMc1);

        Motorcycle standardMc2 = new Motorcycle(
                "mc",
                EngineSize.cc_50,
                McType.scooter,
                Colour.blue,
                Colour.white
        );
        availableMotorcycles.addMotorcycle(standardMc2);

        Motorcycle standardMc3 = new Motorcycle(
                "mc",
                EngineSize.cc_950,
                McType.sport,
                Colour.red,
                Colour.red
        );
        availableMotorcycles.addMotorcycle(standardMc3);

        Motorcycle standardMc4 = new Motorcycle(
                "mc",
                EngineSize.cc_400,
                McType.naked,
                Colour.unpainted,
                Colour.black
        );
        availableMotorcycles.addMotorcycle(standardMc4);

        Accessories helmet = new Accessories("item", AccessoriesList.Helmet.getPrice(), AccessoriesList.Helmet.getName());
        availableAccessories.addAccessories(helmet);

        Accessories sidebag = new Accessories("item", AccessoriesList.Sidebag.getPrice(), AccessoriesList.Sidebag.getName());
        availableAccessories.addAccessories(sidebag);

        Accessories gloves = new Accessories("item", AccessoriesList.Gloves.getPrice(), AccessoriesList.Gloves.getName());
        availableAccessories.addAccessories(gloves);

        Accessories backProtection = new Accessories("item", AccessoriesList.Backprotection.getPrice(), AccessoriesList.Backprotection.getName());
        availableAccessories.addAccessories(backProtection);

        Accessories backpack = new Accessories("item", AccessoriesList.Backpack.getPrice(), AccessoriesList.Backpack.getName());
        availableAccessories.addAccessories(backpack);

        Accessories boots = new Accessories("item", AccessoriesList.Boots.getPrice(), AccessoriesList.Boots.getName());
        availableAccessories.addAccessories(boots);

        Accessories jacket = new Accessories("item", AccessoriesList.Jacket.getPrice(), AccessoriesList.Jacket.getName());
        availableAccessories.addAccessories(jacket);

        Accessories pants = new Accessories("item", AccessoriesList.Pants.getPrice(), AccessoriesList.Pants.getName());
        availableAccessories.addAccessories(pants);
    }






}
