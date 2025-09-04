import java.util.LinkedList;
import java.util.Scanner;;

public class ListadeTarefas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Listas de tarefas");
        LinkedList<String> tarefas = new LinkedList<>();
        tarefas.add("Estudar Java");
        tarefas.add("Fazer exercícios");
        tarefas.add("Ler um livro");
        tarefas.add("Ir ao mercado");
        tarefas.add("Academia");

        System.out.println("Tarefas atuais: " + tarefas);

        System.out.println("\nDigite o nome da tarefa que deseja remover:");
        String remover = scanner.nextLine();

        if (tarefas.remove(remover)) {
            System.out.println("\nTarefa '" + remover + "' removida com sucesso!");
        } else {
            System.out.println("\nTarefa não encontrada!");
        }

        System.out.println("Tarefas restantes: " + tarefas);

        scanner.close();
    }
    
}
