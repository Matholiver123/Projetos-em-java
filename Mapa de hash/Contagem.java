import java.util.HashMap;

public class Contagem {
    public static void main(String[] args) {
        HashMap<String, Double> produtos = new HashMap<>();

        produtos.put("Arroz", 25.0);
        produtos.put("Feijão", 12.5);
        produtos.put("Leite", 6.0);
        produtos.put("Carne", 40.0);
        produtos.put("Pão", 8.0);

        System.out.println("Número de produtos: " + produtos.size());

        produtos.clear();
        System.out.println("Após limpar: " + produtos.size());
    }
}
