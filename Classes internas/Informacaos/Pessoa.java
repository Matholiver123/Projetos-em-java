package Informacaos;

// Classe externa
public class Pessoa {
    String nome;

    // Construtor
    public Pessoa(String nome) {
        this.nome = nome;
    }

    // Classe interna
    public class Endereco {
        String rua;
        int numero;

        // Construtor
        public Endereco(String rua, int numero) {
            this.rua = rua;
            this.numero = numero;
        }

        // Método para exibir os dados
        public void mostrarEndereco() {
            System.out.println("Nome: " + nome); 
            System.out.println("Rua: " + rua);
            System.out.println("Número: " + numero);
        }
    }
}
