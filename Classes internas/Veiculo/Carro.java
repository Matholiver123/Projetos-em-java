package Veiculo;

// Classe Carro
class Carro {
    String modelo;

    // Construtor
    public Carro(String modelo) {
        this.modelo = modelo;
    }

    // Classe interna privada
    private class Motor {
        public String mostrarPotencia() {
            return "Potência: 120cv";
        }
    }

    // Método para acessar o Motor de forma indireta
    public void getMotor() {
        Motor motor = new Motor();
        System.out.println("Modelo: " + modelo + " | " + motor.mostrarPotencia());
    }
}

