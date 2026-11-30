package Model;

public class Motorcycle {
    private String engineSize;
    private int engineSizePrice;
    private String type;
    private int typePrice;
    private String primaryColour;
    private int primaryColourPrice = 1000;
    private String secondaryColour;
    private int secondaryColourPrice = 1000;
    private int totalPrice;

    public Motorcycle() {
        engineSize = "50";
        type = "naked";
        primaryColour = "unpainted";
        secondaryColour = "unpainted";
        totalPrice = setTotalPrice(engineSizePrice, typePrice, primaryColourPrice, secondaryColourPrice);
    }

    public Motorcycle(
            String engineSize,
            String type,
            String primaryColour,
            String secondaryColour,
            double price
    ) {
        setEngineSize(engineSize);
        setType(type);
        setPrimaryColour(primaryColour);
        setSecondaryColour(secondaryColour);
        setTotalPrice(engineSizePrice, typePrice, primaryColourPrice, secondaryColourPrice);
    }

    public String setEngineSize(String engineSize) {
        if(engineSize.equals("50")){
            this.engineSize = engineSize;
            this.engineSizePrice = 1000;

        } else if(engineSize.equals("125")){
            this.engineSize = engineSize;
            this.engineSizePrice = 5000;

        } else if(engineSize.equals("250")) {
            this.engineSize = engineSize;
            this.engineSizePrice = 8000;

        } else if(engineSize.equals("400")){
            this.engineSize = engineSize;
            this.engineSizePrice = 15000;

        } else if(engineSize.equals("650")){
            this.engineSize = engineSize;
            this.engineSizePrice = 25000;

        } else if(engineSize.equals("800")){
            this.engineSize = engineSize;
            this.engineSizePrice = 40000;

        } else if(engineSize.equals("950")){
            this.engineSize = engineSize;
            this.engineSizePrice = 80000;

        }
    }

    public String setType(String type) {
        if(type.equals("naked")){
            this.type = type;
            this.typePrice = 15000;

        } else if(type.equals("sport")){
            this.type = type;
            this.typePrice = 30000;

        } else if(type.equals("cruiser")){
            this.type = type;
            this.typePrice = 35000;

        } else if(type.equals("touring")){
            this.type = type;
            this.typePrice = 45000;

        } else if(type.equals("adventure")){
            this.type = type;
            this.typePrice = 50000;

        } else if(type.equals("scooter")){
            this.type = type;
            this.typePrice = 20000;

        } else if(type.equals("retro")){
            this.type = type;
            this.typePrice = 50000;
        }
    }

    public String setPrimaryColour(String primaryColour) {
        if(primaryColour.equals("unpainted")){
            this.primaryColour = primaryColour;
            this.primaryColourPrice = 0;

        } else if(primaryColour.equals("white")){
            this.primaryColour = primaryColour;

        } else if(primaryColour.equals("black")){
            this.primaryColour = primaryColour;

        } else if(primaryColour.equals("silver")){
            this.primaryColour = primaryColour;

        } else if(primaryColour.equals("red")){
            this.primaryColour = primaryColour;

        } else if(primaryColour.equals("green")){
            this.primaryColour = primaryColour;

        } else if(primaryColour.equals("blue")){
            this.primaryColour = primaryColour;

        } else if(primaryColour.equals("yellow")){
            this.primaryColour = primaryColour;

        } else if(primaryColour.equals("orange")){
            this.primaryColour = primaryColour;

        }

    }

    public String setSecondaryColour(String secondaryColour) {
        if(secondaryColour.equals("unpainted")){
            this.secondaryColour = secondaryColour;
            this.secondaryColourPrice = 0;

        } else if(secondaryColour.equals("white")){
            this.secondaryColour = secondaryColour;

        } else if(secondaryColour.equals("black")){
            this.secondaryColour = secondaryColour;

        } else if(secondaryColour.equals("silver")){
            this.secondaryColour = secondaryColour;

        } else if(secondaryColour.equals("red")){
            this.secondaryColour = secondaryColour;

        } else if(secondaryColour.equals("green")){
            this.secondaryColour = secondaryColour;

        } else if(secondaryColour.equals("blue")){
            this.secondaryColour = secondaryColour;

        } else if(secondaryColour.equals("yellow")){
            this.secondaryColour = secondaryColour;

        } else if(secondaryColour.equals("orange")){
            this.secondaryColour = secondaryColour;

        }
    }

    public int setTotalPrice(int engineSizePrice, int typePrice, int primaryColourPrice, int secondaryColourPrice) {
        this.totalPrice = engineSizePrice + typePrice + primaryColourPrice + secondaryColourPrice;
    }

    public String getEngineSize() {
        return engineSize;
    }

    public String getType() {
        return type;
    }

    public String getPrimaryColour() {
        return primaryColour;
    }

    public String getSecondaryColour() {
        return secondaryColour;
    }

    public int getTotalPrice() {
        return totalPrice;
    }
}
