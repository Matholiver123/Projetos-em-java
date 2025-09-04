package Semana;

public class Main {
    public static void main(String[] args) {
        Dias diaAtual = Dias.SEGUNDA;

        switch (diaAtual) {
            case DOMINGO:
            case SABADO:
                System.out.println("Final de semana.");
                break;
            case SEGUNDA:
            case TERCA:
            case QUARTA:
            case QUINTA:
            case SEXTA:
                System.out.println("Dia útil.");
                break;
            
        }
    }
}
