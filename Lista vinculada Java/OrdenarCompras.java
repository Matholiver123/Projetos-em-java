import java.util.ArrayList;
import java.util.Collections; 

public class OrdenarCompras{
public static void main(String[] args) {
    ArrayList<String> compras = new ArrayList<String>();
    compras.addLast("Arroz");
    compras.addLast("Feijão");
    compras.addLast("Carne");
    compras.addLast("Batata");
    compras.addLast("Pão");

    Collections.sort(compras);

    System.out.println("Lista de compras em ordem alfabética:");
    for(String item : compras){
        System.out.println(item);
    }
}
}