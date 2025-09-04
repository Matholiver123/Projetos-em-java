package Dataatual;
import java.time.LocalDate; // importa o LocalDate class

public class Main {
  public static void main(String[] args) {
    LocalDate myObj = LocalDate.now(); // Create a date object
    System.out.println(myObj); // Display the current date

    // Ano, mês e dia separados
    System.out.println("Ano: " + myObj.getYear());
    System.out.println("Mês: " + myObj.getMonthValue());
    System.out.println("Dia: " + myObj.getDayOfMonth());
  }
}