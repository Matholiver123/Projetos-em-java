import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class OrdenarPalavras {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> palavras = new ArrayList<String>();
        palavras.add("banana");
        palavras.add("maçã");
        palavras.add("laranja");
        palavras.add("uva");
        palavras.add("abacaxi");
        palavras.add("manga");
        palavras.add("pera");
        palavras.add("caju");

        Collections.sort(palavras);

        System.out.println("Palavras em ordem alfabética:");
        for(String palavra : palavras){
            System.out.println(palavra);
        }

        System.out.println("\nDigite uma nova palavra para adicionar:");
        String novaPalavra = scanner.nextLine();

        palavras.add(novaPalavra);
        Collections.sort(palavras);

        System.out.println("\nLista atualizada em ordem alfabética:");
        for(String palavra : palavras){
            System.out.println(palavra);
        }

        scanner.close();
    }
}
