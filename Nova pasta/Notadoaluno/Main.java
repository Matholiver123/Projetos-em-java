package Notadoaluno;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma nota:");
        double nota1 = scanner.nextDouble();

        System.out.println("Digite uma nota:");
        double nota2 = scanner.nextDouble();

        System.out.println("Digite uma nota:");
        double nota3 = scanner.nextDouble();

        double media = (nota1 + nota2 + nota3) / 3.0;

        if (media == 5) {
            System.out.println("Recuperação");
        } else if (media >= 7) {
            System.out.println("Aprovado!");
        } else {
            System.out.println("Reprovado!");
        }
    }
}
