package Conta;

public class Main {
    public static void main(String[] args) {
        Banco.Cliente cliente1 = new Banco.Cliente("Matheus", 1500.00);
        Banco.Cliente cliente2 = new Banco.Cliente("Elisa", 3200.50);

        cliente1.mostrarDados();
        cliente2.mostrarDados();
    }
}

