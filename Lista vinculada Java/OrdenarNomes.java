import java.util.ArrayList;
import java.util.Collections;  

public class OrdenarNomes {
  public static void main(String[] args) {
    ArrayList<String> nome = new ArrayList<String>();
    nome.addLast("Matheus");
    nome.addLast("Lucas");
    nome.addLast("Pedro");
    nome.addLast("Ana");
    nome.addLast("Luiza");
   
    Collections.sort(nome, Collections.reverseOrder()); 

    System.out.println("Nomes em ordem alfabética decrescente:");
    for (String n : nome) {
      System.out.println(n);
  }
}
}