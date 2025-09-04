import java.util.ArrayList;


public class ListaNomes{
    public static void main(String[] args) {
        ArrayList<String> nome = new ArrayList<String>();
        nome.add("Matheus");
        nome.add("Raphael");
        nome.add("Maria");
        nome.add("João");
        nome.add("Júlia");

        System.out.println("Nome na posição 2: " + nome.get(2));

        for (int i = 0; i < nome.size(); i++) {
            System.out.println(nome.get(i));
        }
        
    }
}