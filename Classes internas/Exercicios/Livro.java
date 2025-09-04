package Exercicios;

public class Livro {
    // atributo da classe externa
    String titulo;

    // construtor
    public Livro(String titulo) {
        this.titulo = titulo;
    }

    // classe interna
    public class Pagina {
        public void mostrarLivro() {
            System.out.println("Título do livro: " + titulo);
        }
    }

    // método main
    public static void main(String[] args) {
        Livro livro = new Livro("O Senhor dos Anéis"); // cria um livro
        Livro.Pagina pagina = livro.new Pagina(); // cria uma página ligada ao livro
        pagina.mostrarLivro(); // exibe o título
    }
}
