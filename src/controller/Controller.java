package controller;

//only imports what is strictly necessary from view-package
import Model.*;
import view.CustomBikeFrame;
import view.MainFrame;
import view.ButtonType;

public class Controller {
    private MainFrame view;
    private CustomBikeFrame newBikeType;
    private ButtonType currentLeftMenu = ButtonType.NoChoice;
    private AvailableMotorcycles availableMotorcycles;
    private AvailableAccessories availableAccessories;
    private OrderManager orderManager;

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

    /*
    //This method is only used for test purposes - remove when no longer needed
    private void loadStringTestValues() {
        mcMenuString = new String[10];
        accessoriesMenuString = new String[10];
        orderHistoryMenuString = new String[10];
        order1Simulation = new String[10];
        currentOrderArray = new String[10];

        mcMenuString[0] = "mc0, storlek: 350 cc, typ: Naked, colour1, colour2, Pris0";
        mcMenuString[1] = "mc1, storlek: 500 cc, typ: Cruiser,  colour1, colour2, Pris1";
        mcMenuString[2] = "mc2, storlek: 650 cc, typ: Sport,  colour1, colour2, Pris2";
        mcMenuString[3] = "mc3, storlek: 800 cc, typ: Touring,  colour1, colour2, Pris3";

        accessoriesMenuString[0] = "Hjälm, Pris11";
        accessoriesMenuString[1] = "Sidoväska, Pris22";

        orderHistoryMenuString[0] = "order1: kostnad:100";
        orderHistoryMenuString[1] = "order2: kostand:200";

        order1Simulation[0] = "Order 1";
        order1Simulation[1] = "mc1 Pris1";
        order1Simulation[2] = "mc2 Pris2";
        order1Simulation[3] = "Hjälm Pris11";

    }
    */

    //This method is called by class MinFrame when a button in teh GUI is pressed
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

    private void updateCurrentOrder(){
        Order order = orderManager.getCurrentOrder();
        view.populateRightPanel(order.getProductList());
        view.setTextCostLabelRightPanel("Total Cost: " + order.getTotalPrice() + " kr");
        view.setTextCostLabelRightPanel("Current Order");
    }

    public void addItemToOrder(int selectionIndex) {
        if (selectionIndex == -1){
            return;
        }
        switch (currentLeftMenu){
            case Motorcycles:
                orderManager.addProduct(availableMotorcycles.getMotorcycle(selectionIndex));
                break;

            case Accessories:
                orderManager.addProduct(availableAccessories.getItem(selectionIndex));
                break;

            default:
                return;
        }
        updateCurrentOrder();
    }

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

    public void setToMotorcycleMenu() {
        currentLeftMenu = ButtonType.Motorcycles;
        view.populateLeftPanel(availableMotorcycles.getMotorcycleList());
        updateCurrentOrder();
        //view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        view.enableAllButtons();
        view.disableMotorcycleMenuButton();
        view.disableViewSelectedOrderButton();
    }

    public void setToAccessoriesMenu() {
        currentLeftMenu = ButtonType.Accessories;
        view.populateLeftPanel(availableAccessories.getAccessoriesList());
        updateCurrentOrder();
        //view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        view.enableAllButtons();
        view.disablePerUnitItemMenuButton();
        view.disableViewSelectedOrderButton();
    }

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

    public void addNewMotorcycle() {
        newBikeType = new CustomBikeFrame(this);
        //For grade VG: Add more code to save the new motorcycle and update menu.
        view.enableAllButtons();
    }

    public void placeOrder() {
        if (orderManager.placeOrder()){
            updateCurrentOrder();
        }
    }
    /*
    Gets all values to controller from model enumerations.
    For GUI functions.
     */
    public String[] getEngineSizes(){
        EngineSize[] sizes = EngineSize.values();
        String[] result = new String[sizes.length];

        for (int i = 0; i < sizes.length; i++){
            result[i] = sizes[i].toString();
        }
        return result;
    }

    public String[] getMcType(){
        McType[] types = McType.values();
        String[] result = new String[types.length];

        for (int i = 0; i < types.length; i++){
            result[i] = types[i].toString();
        }
        return result;
    }

    public String[] getColour(){
        Colour[] colours = Colour.values();
        String[] result = new String[colours.length];

        for (int i = 0; i < colours.length; i++){
            result[i] = colours[i].toString();
        }
        return result;
    }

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
