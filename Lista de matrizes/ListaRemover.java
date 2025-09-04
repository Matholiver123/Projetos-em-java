import java.util.ArrayList;

public class ListaRemover {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<Integer>();

        for (int i = 1; i <= 10; i++) {
            numeros.add(i);
        }

        System.out.println("Lista original: " + numeros);

        numeros.removeIf(n -> n % 2 == 0);

        System.out.println("Lista sem pares: " + numeros);
    }
}
