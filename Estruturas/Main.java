import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<Integer> numeros = new HashSet<Integer>();

        numeros.add(10);
        numeros.add(20);
        numeros.add(30);
        numeros.add(20); // duplicado
        numeros.add(40);

        System.out.println(numeros);
        
    }
}
