import java.util.HashSet;
public class Verificarelementos {
    public static void main(String[] args) {
        HashSet<Integer> numeros = new HashSet<>();
       for(int i = 1; i < 10; i++){
        numeros.add(i);
       }
       
       System.out.println(numeros.contains(5)); 
       numeros.remove(5); 
       System.out.println(numeros);
    }
}
