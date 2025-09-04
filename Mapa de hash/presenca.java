import java.util.HashMap;

public class presenca {
    public static void main(String[] args) {
        HashMap<String, Boolean> presenca = new HashMap<>();

        presenca.put("Ana", true);
        presenca.put("Lucas", false);
        presenca.put("Pedro", true);
        presenca.put("Maria", true);
        presenca.put("João", false);

        System.out.println("Lista de Presença:");
        for (String nome : presenca.keySet()) {
            System.out.println("Nome: " + nome + " - Presente: " + presenca.get(nome));
        }
    }
}
