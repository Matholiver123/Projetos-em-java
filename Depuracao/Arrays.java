public class Arrays {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("Array criado com 5 elementos.");

        System.out.println("Tentando acessar o elemento na posição 6 do array...");

        try {
            int valor = numbers[6];
            System.out.println("Valor na posição 6: " + valor);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: posição inválida! Não existe índice 6 no array.");
            System.out.println("Mensagem do erro: " + e.getMessage());
        }

        System.out.println("Fim do programa.");
    }
}
