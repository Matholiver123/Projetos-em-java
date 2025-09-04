package Comparardatas;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a primeira data (yyyy-MM-dd):");
        String data1Str = scanner.nextLine();

        System.out.println("Digite a segunda data (yyyy-MM-dd):");
        String data2Str = scanner.nextLine();

        // Converter para LocalDate
        LocalDate data1 = LocalDate.parse(data1Str);
        LocalDate data2 = LocalDate.parse(data2Str);

        // Comparar datas
        if (data1.isBefore(data2)) {
            System.out.println("A primeira data é mais antiga.");
        } else if (data1.isAfter(data2)) {
            System.out.println("A segunda data é mais antiga.");
        } else {
            System.out.println("As duas datas são iguais.");
        }

        scanner.close();
    }
}
