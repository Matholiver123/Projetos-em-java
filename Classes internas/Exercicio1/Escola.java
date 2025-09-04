package Exercicio1;

public class Escola {
    String nome;

    // construtor
    public Escola(String nome) {
        this.nome = nome;
    }

    // classe interna
    public class Aluno {
        String nomeAluno;

        public Aluno(String nomeAluno) {
            this.nomeAluno = nomeAluno;
        }

        public void mostrarInfo() {
            System.out.println("Escola: " + nome + " | Aluno: " + nomeAluno);
        }
    }

    // main
    public static void main(String[] args) {
        Escola escola = new Escola("Escola Futuro Brilhante");

        // criando 3 alunos
        Escola.Aluno aluno1 = escola.new Aluno("Matheus");
        Escola.Aluno aluno2 = escola.new Aluno("Nicolas");
        Escola.Aluno aluno3 = escola.new Aluno("Elisa");

        // exibindo com loop
        Escola.Aluno[] alunos = {aluno1, aluno2, aluno3};
        for (Escola.Aluno a : alunos) {
            a.mostrarInfo();
        }
    }
}
