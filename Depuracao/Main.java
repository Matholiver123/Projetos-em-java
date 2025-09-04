import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita o primeiro número
        System.out.print("Digite o primeiro número inteiro: ");
        int numero1 = scanner.nextInt();
        System.out.println("Número 1 digitado: " + numero1);

        // Solicita o segundo número
        System.out.print("Digite o segundo número inteiro: ");
        int numero2 = scanner.nextInt();
        System.out.println("Número 2 digitado: " + numero2);

        // Mensagem da operação que será realizada
        System.out.println("Operação: divisão do primeiro número pelo segundo");

        // Tenta fazer a divisão
        try {
            int resultado = numero1 / numero2;
            System.out.println("Resultado da divisão: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Erro: não é possível dividir por zero!");
        }

        scanner.close();
    }
}
