import java.util.TreeSet;

public class Palavras {
    public static void main(String[] args) {
        TreeSet<String> palavras = new TreeSet<>();
        palavras.add("Java");
        palavras.add("Python");
        palavras.add("C++");
        palavras.add("Kotlin");
        palavras.add("Ruby");
        palavras.add("Go");

        System.out.println("Tamanho: " + palavras.size());
        palavras.clear(); 
        System.out.println("Tamanho após limpar: " + palavras.size());

    }
}
