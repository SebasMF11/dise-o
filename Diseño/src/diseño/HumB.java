package diseño;

public class HumB {

    private String id;

    public HumB(String id) {
        this.id = id;
    }

    public double humedadDecimal() {
        return 0.40 + Math.random() * 0.20;
    }

    public String getId() {
        return id;
    }
}
