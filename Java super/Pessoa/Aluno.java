package Pessoa;

public class Aluno extends Pessoa {
   String nome = "Aluno";

    public void mostrarNome(){
        System.out.println("Nome do Aluno: " + nome);
        System.out.println("Nome da Pessoa: " + super.nome);
    }
    
}
