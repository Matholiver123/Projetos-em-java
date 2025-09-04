import java.util.LinkedList;

public class ListadeCompras {
    public static void main(String[] args) {
        LinkedList<String> compras = new LinkedList<>();
        compras.addLast("Arroz");
        compras.addLast("Feijão");
        compras.addLast("Carne");
        compras.addLast("Batata");
        compras.addLast("Pão");
        
        System.out.println("Primeiro item: " + compras.getFirst());
        System.out.println("Último item: " + compras.getLast());

        System.out.println("\nLista de compras:");

        System.out.println("Lista de compras:");
        for(String item : compras){
            System.out.println(item);
        }
    }
}
