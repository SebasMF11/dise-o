package diseño;

public class TemK {

    private String id;

    public TemK(String id) {
        this.id = id;
    }

    public double tempK() {
        return 290 + Math.random() * 5;
    }

    public String getId() {
        return id;
    }
}
