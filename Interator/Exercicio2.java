import java.util.ArrayList;
import java.util.Iterator;

public class Exercicio2 {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<Integer>();
        for(int i = 1; i <= 10; i++) {
            numeros.add(i);
        }

        Iterator<Integer> it = numeros.iterator();
        while(it.hasNext()) {
            int num = it.next();
            if(num % 2 == 0) {
                it.remove(); // remove números pares
            }
        }

        System.out.println("Números ímpares: " + numeros);
    }
}
