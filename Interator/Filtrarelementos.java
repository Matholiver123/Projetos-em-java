import java.util.ArrayList;
import java.util.Iterator;

public class Filtrarelementos {
    public static void main(String[] args) {
        ArrayList<String> palavras = new ArrayList<String>();
        palavras.add("Abacaxi");
        palavras.add("Banana");
        palavras.add("Amora");
        palavras.add("Maçã");
        palavras.add("Acerola");
        palavras.add("Laranja");

        Iterator<String> it = palavras.iterator();
        System.out.println("Palavras que começam com 'A':");
        while(it.hasNext()) {
            String palavra = it.next();
            if(palavra.startsWith("A")) {
                System.out.println(palavra);
            }
        }
    }
}
