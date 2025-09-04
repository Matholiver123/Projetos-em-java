package Informacaos;

public class Main {
    public static void main(String[] args) {
        // Criando objeto Pessoa
        Pessoa pessoa = new Pessoa("Matheus");

        // Criando objeto Endereco da classe interna
        Pessoa.Endereco endereco = pessoa.new Endereco("Rua das Flores", 123);

        // Exibindo os dados
        endereco.mostrarEndereco();
    }
}
