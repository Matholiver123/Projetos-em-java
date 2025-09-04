import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class FiladeAtendimento {
public static void main(String[] args) {
    LinkedList<String> fila = new LinkedList<>();
    fila.addLast ("Matheus");
    fila.addLast ("Ana");
    fila.addLast ("Lincoln");
    fila.addLast ("Maria");
    fila.addLast ("Lucas");

    System.out.println("Fila inicial: " + fila);

    System.out.println("Primeiro da fila: " + fila.getFirst());

    fila.removeFirst();


    System.out.println("Fila após atendimento: " + fila);

}    
}
