import java.util.ArrayList;
import java.util.LinkedList;


public class ListadeNomes {

    public static void main(String[] args) {
        LinkedList<String> nome = new LinkedList<String>();
        nome.add ("Matheus");
        nome.add ("Ana");
        nome.add ("Lincoln");
        nome.add ("Maria");
        nome.add ("Lucas");

        for(int i = 0; i < nome.size(); i++ ){
            System.out.println(nome);
        }
        nome.removeFirst();
        nome.removeLast();

        System.out.println("\nLista após remover o primeiro e o último:");
        for (String n : nome) {
            System.out.println(n);
    }
}
}