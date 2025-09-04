package Geometricas;

public class Circulo extends Forma{
    String nome = "Circulo";
    public void mostrarFormar(){
        System.out.println("Nome da subclasse: " + this.nome);
        System.out.println("Nome da superclasse: " + super.nome);
    }
    
}
