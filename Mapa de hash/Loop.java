import java.util.HashMap;

public class Loop {
    public static void main(String[] args) {
        HashMap<String, String> paises = new HashMap<>();

        paises.put("Brasil", "América do Sul");
        paises.put("Canadá", "América do Norte");
        paises.put("Japão", "Ásia");
        paises.put("França", "Europa");
        paises.put("África do Sul", "África");

        System.out.println("Países:");
        for (String p : paises.keySet()) {
            System.out.println(p);
        }

        System.out.println("\nContinentes:");
        for (String c : paises.values()) {
            System.out.println(c);
        }

        System.out.println("\nPaís + Continente:");
        for (String p : paises.keySet()) {
            System.out.println("País: " + p + " - Continente: " + paises.get(p));
        }
    }
}
