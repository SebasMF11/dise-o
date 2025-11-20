package diseño;

public class Diseño {

    public static void main(String[] args) {

        Sensor s1 = new Adapter(new TemF("TempA-01"));
        Sensor s2 = new Adapter(new TemK("TempB-02"));
        Sensor s3 = new Adapter(new HumA("HumA-50"));
        Sensor s4 = new Adapter(new HumB("HumB-77"));

        System.out.println("Lecturas Normalizadas");
        leer(s1);
        leer(s2);
        leer(s3);
        leer(s4);
    }

    public static void leer(Sensor s) {
        System.out.println("El sensor " + s.id() + " esta midiendo " + s.tipo() + " y el valor es: " + String.format("%.2f", s.Valor()) + "" + s.unidad()
        + " tiempo: " + s.tiempo()
        );
    }
}
