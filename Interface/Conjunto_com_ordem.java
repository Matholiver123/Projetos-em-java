import java.util.LinkedHashSet;

public class Conjunto_com_ordem {
    public static void main(String[] args) {
        LinkedHashSet<String> cidades = new LinkedHashSet<>();
        cidades.add("São Paulo");
        cidades.add("Rio de Janeiro");
        cidades.add("Belo Horizonte");
        cidades.add("Curitiba");
        cidades.add("Recife");

        System.out.println(cidades); 
        cidades.remove("Curitiba");
        System.out.println(cidades); 
    }
}
