package Instrumento;

public class Flauta extends Instrumento{
    @Override
    public void tocar() {
        super.tocar(); // chama o método da classe pai
        System.out.println("A flauta está tocando uma música alegre.");
    }
}
