package Pedido;

// Classe principal
public class Main {
    public static void main(String[] args) {
        // Criando uma variável com um status
        StatusPedido pedidoAtual = StatusPedido.PROCESSANDO;

        // Usando switch para agir dependendo do status
        switch (pedidoAtual) {
            case PENDENTE:
                System.out.println("Pedido aguardando pagamento.");
                break;
            case PROCESSANDO:
                System.out.println("Pedido está sendo preparado.");
                break;
            case ENVIADO:
                System.out.println("Pedido foi enviado ao cliente.");
                break;
            case ENTREGUE:
                System.out.println("Pedido entregue com sucesso!");
                break;
            case CANCELADO:
                System.out.println("Pedido foi cancelado.");
                break;
        }

        // Percorrendo todos os status
        System.out.println("\nTodos os status possíveis:");
        for (StatusPedido status : StatusPedido.values()) {
            System.out.println(status);
        }
    }
}
