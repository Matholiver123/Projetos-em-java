package Semana;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        LocalDate hoje = LocalDate.now();
        LocalDate proximaSemana = hoje.plusDays(7);

        // Formatar a data
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String dataFormatada = proximaSemana.format(formato);

        System.out.println("Data da próxima semana: " + dataFormatada);
    }
}
