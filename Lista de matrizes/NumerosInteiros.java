import java.util.ArrayList;
public class NumerosInteiros {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<Integer> ();
        for (int i = 1; i <= 10; i++) {
            numeros.add(i); 
        }

        int soma = 0;

    
        for (int n : numeros) {
            soma += n;
        }

        
        System.out.println("Números: " + numeros);
        System.out.println("Soma total: " + soma);
    }
}

