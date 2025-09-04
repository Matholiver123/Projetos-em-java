package Veiculo;

// Classe principal com main
public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Fusca");


        // ✅ Acessando indiretamente com método getMotor()
        carro.getMotor();
    }
}

