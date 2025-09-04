import java.util.ArrayList;

public class Listanome1 {
    public static void main(String[] args) {
        ArrayList<String> nome = new ArrayList<String>();
        nome.add("Matheus"); 
         nome.add("João"); 
         nome.add("Maria");
         nome.add("Nicolas");
         nome.add("Isabelly");

         System.out.println("Primeiro nome: " + nome.get(0));

        System.out.println("Último nome: " + nome.get(nome.size() - 1));

        nome.set(1, "Lincoln"); 
       
        System.out.println("Lista atualizada: " + nome);

    }
}
