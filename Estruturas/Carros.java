import java.util.Iterator;
import java.util.ArrayList;

public class Carros {
  public static void main(String[] args) {
    
    ArrayList<String> cars = new ArrayList<String>();
    cars.add("Volvo");
    cars.add("BMW");
    cars.add("Ford");
    cars.add("Mazda");

    Iterator<String> it = cars.iterator();

    while(it.hasNext()) {
      System.out.println(it.next());
    }
  }
}