package diseño;

public class TemF {

    private String id;

    public TemF(String id) {
        this.id = id;
    }

    public double tempF() {
        return 80 + Math.random() * 10;
    }

    public String getId() {
        return id;
    }
}
