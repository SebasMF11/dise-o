package diseño;

import java.time.Instant;

public interface Sensor {
    double Valor();  
    String unidad(); 
    String tipo();
    String id();
    Instant tiempo();
}
