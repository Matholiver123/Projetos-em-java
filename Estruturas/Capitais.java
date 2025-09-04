import java.util.HashMap;

public class Capitais{
  public static void main(String[] args) {
    HashMap<String, Double> notas = new HashMap<String, Double>();

    notas.put("Nome do aluno: Matheus", 10.0);
    notas.put("Nome do aluno: Lucas", 5.5);
    notas.put("Nome do aluno: Rafael" , 1.2);
    notas.put("Nome do aluno: Luiza" , 7.6);
    
     
     System.out.println("Todos os alunos:");
     for (String aluno : notas.keySet()) {
         System.out.println(aluno);
     }

     System.out.println("\nTodas as notas:");
     for (Double nota : notas.values()) {
         System.out.println(nota);
     }

     System.out.println("\nNota do Matheus: " + notas.get("Matheus"));
     
     System.out.println("\nAlunos e suas notas:");
     for (String aluno : notas.keySet()) {
         System.out.println(aluno + ": " + notas.get(aluno));
     }
    
  }
}