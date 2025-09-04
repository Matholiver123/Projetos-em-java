import java.util.ArrayList;
import java.util.Collections; 

public class OrdenarIdade {
public static void main(String[] args) {
    ArrayList<Integer> idade = new ArrayList<Integer>();
    idade.add(33);
    idade.add(20);
    idade.add(96);
    idade.add(10);

    Collections.sort(idade);
        System.out.println("Idade em ordem crescente:");
        for (Integer n : idade) {
            System.out.println(n);
        }
        
    Collections.sort(idade, Collections.reverseOrder()); 
   System.out.println("Idade em ordem decrescente:");

   for (Integer n : idade) {
    System.out.println(n);
}
}
}