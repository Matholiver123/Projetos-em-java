package Horaatual;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        
    
    LocalTime myLocalTime = LocalTime.now();
    System.out.println(myLocalTime);

     // Hora, minuto e segundo separados
     System.out.println("Hora: " + myLocalTime.getHour());
     System.out.println("Minuto: " + myLocalTime.getMinute());
     System.out.println("Segundo: " + myLocalTime.getSecond());
    }

}
