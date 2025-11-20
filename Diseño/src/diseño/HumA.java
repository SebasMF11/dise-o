package diseño;

public class HumA {

    private String id;

    public HumA(String id) {
        this.id = id;
    }

    public String humedadString() {
        return (40 + (int) (Math.random() * 20)) + "%";
    }

    public String getId() {
        return id;
    }
}
