import java.util.LinkedList;
import java.util.Scanner;

public class Carros {
    public static void main(String[] args) {
        LinkedList<String> carros = new LinkedList<>();
        carros.addFirst ("Volvo");
        carros.addFirst("BMW");
        carros.addFirst("Ford");
        carros.addFirst("Mazda");

        for(int i = 0; i < carros.size(); i++ ){
            System.out.println(carros);
        }
        carros.removeFirst();

        System.out.println("\nLista após remover o primeiro e o último:");
        for (String n : carros) {
            System.out.println(n);

        }
    }

    
}
