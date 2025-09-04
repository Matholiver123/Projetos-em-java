package Cores;

public class Main {
    public static void main(String[] args) {
        for (Cores cor : Cores.values()) {
            System.out.println("Cor: " + cor + " | Código: " + cor.getCodigo());
        }
    }
}

