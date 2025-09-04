import java.util.ArrayList;
import java.util.Iterator;

public class nomes {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<String>();
        nomes.add("Matheus");
        nomes.add("Ana");
        nomes.add("Lucas");
        nomes.add("Maria");
        nomes.add("Pedro");

        Iterator<String> it = nomes.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
