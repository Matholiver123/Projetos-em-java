package Conta;

// Classe Banco
class Banco {

    // Classe interna estática
    static class Cliente {
        String nome;
        double saldo;

        public Cliente(String nome, double saldo) {
            this.nome = nome;
            this.saldo = saldo;
        }

        public void mostrarDados() {
            System.out.println("Cliente: " + nome + " | Saldo: R$ " + saldo);
        }
    }
}