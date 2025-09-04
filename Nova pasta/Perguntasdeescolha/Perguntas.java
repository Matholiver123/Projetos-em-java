package Perguntasdeescolha;
import java.util.Scanner;

public class Perguntas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual seu prato favorito?");
        String prato = scanner.nextLine();

        System.out.println("Você gosta de comida apimentada? (true/false)");
        boolean gostaApimentada = scanner.nextBoolean();

        System.out.println("Prato favorito:" + prato);
        System.out.println("Gosta de apimentada?" + gostaApimentada);

        scanner.close();
    }
}
