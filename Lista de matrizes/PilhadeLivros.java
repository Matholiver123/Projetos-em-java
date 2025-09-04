import java.util.LinkedList;
import java.util.Scanner;

public class PilhadeLivros {
    public static void main(String[] args) {
        LinkedList<String> pilha = new LinkedList<>();
        pilha.addLast ("Matheus");
        pilha.addLast ("Ana");
        pilha.addLast ("Lincoln");
        pilha.addLast ("Maria");
        pilha.addLast ("Lucas");

        pilha.removeFirst();
       System.out.println("Fila após atendimento: " + pilha);
    }
}
