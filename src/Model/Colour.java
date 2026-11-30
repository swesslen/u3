package Model;

public enum Colour {
    unpainted(0),
    white(1000),
    black(1000),
    silver(1000),
    red(1000),
    green(1000),
    blue(1000),
    yellow(1000),
    orange(1000),
    ;

    private final int price;

    Colour (int price){
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
