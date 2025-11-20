package diseño;

import java.time.Instant;

public class Adapter implements Sensor {

    private Object device;

    public Adapter(Object device) {
        this.device = device;
    }

    @Override
    public double Valor() {

        // pa las temperaturas
        if (device instanceof TemF) {
            TemF a = (TemF) device;
            return (a.tempF() - 32) * 5 / 9;
        }

        if (device instanceof TemK) {
            TemK b = (TemK) device;
            return b.tempK() - 273.15;
        }

        // pa la humedad
        if (device instanceof HumA) {
            HumA c = (HumA) device;
            return Double.parseDouble(c.humedadString().replace("%", ""));
        }

        if (device instanceof HumB) {
            HumB d = (HumB) device;
            return d.humedadDecimal() * 100;
        }

        return 0.0;
    }

    @Override
    public String unidad() {
        if (device instanceof TemF || device instanceof TemK) {
            return "°C";
        } else {
            return "%";
        }
    }

    @Override
    public String tipo() {
        if (device instanceof TemF || device instanceof TemK) {
            return "temperatura";
        } else {
            return "humedad";
        }
    }

    @Override
    public String id() {
        if (device instanceof TemF) {
            return ((TemF) device).getId();
        }
        if (device instanceof TemK) {
            return ((TemK) device).getId();
        }
        if (device instanceof HumA) {
            return ((HumA) device).getId();
        }
        if (device instanceof HumB) {
            return ((HumB) device).getId();
        }
        return "desconocido";
    }

    @Override
    public Instant tiempo() {
        return Instant.now();
    }
}
