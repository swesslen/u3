package Model;

public enum McType {
    naked(15000),
    sport(30000),
    cruiser(35000),
    touring(45000),
    adventure(50000),
    scooter(20000),
    retro(50000);

    private final int price;

    McType(int price){
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
