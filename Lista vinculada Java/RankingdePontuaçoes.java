import java.util.ArrayList;
import java.util.Collections; 

public class RankingdePontuaçoes {
    public static void main(String[] args) {
        ArrayList<Integer> pontuacoes  = new ArrayList<Integer>();
        pontuacoes.add(10);
        pontuacoes.addLast(20);
        pontuacoes.addLast(30);
        pontuacoes.addLast(50);
        pontuacoes.addLast(40);

        Collections.sort(pontuacoes, Collections.reverseOrder()); 
        System.out.println(pontuacoes); 

        for (int i : pontuacoes) {
          System.out.println(i);
        }

    }
}
