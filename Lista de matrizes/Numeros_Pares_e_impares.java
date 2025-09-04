import java.util.LinkedList;

public class Numeros_Pares_e_impares {
    public static void main(String[] args) {
        LinkedList<Integer> numeros = new LinkedList<>();

        for (int i = 1; i <= 20; i++) {
            numeros.add(i);
        }

        System.out.println("Lista inicial: " + numeros);

        numeros.removeIf(n -> n % 2 != 0);

        System.out.println("Apenas números pares: " + numeros);
    }
}
