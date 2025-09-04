import java.util.HashMap;

public class Acessarelementos {
    public static void main(String[] args) {
        HashMap<String, Integer> idades = new HashMap<>();

        idades.put("Ana", 20);
        idades.put("Lucas", 25);
        idades.put("Pedro", 30);
        idades.put("Maria", 22);

        System.out.println("Idade do Lucas: " + idades.get("Lucas"));

        // Removendo Pedro
        idades.remove("Pedro");

        System.out.println("Mapa atualizado: " + idades);
    }
}
