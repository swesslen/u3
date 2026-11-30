package Model;

public enum EngineSize {
    cc_50(50, 1000),
    cc_125(125, 5000),
    cc_250(250, 8000),
    cc_400(400, 15000),
    cc_650(650, 25000),
    cc_800(800, 40000),
    cc_950(950, 80000);

    private final int cc;
    private final int price;

    EngineSize(int cc, int price) {

        this.cc = cc;
        this.price = price;
    }

    public int getCc() {
        return cc;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return cc + "cc";
    }
}
