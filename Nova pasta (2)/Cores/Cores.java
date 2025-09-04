package Cores;
enum Cores {
    AZUL(0x0000FF),
    VERMELHO(0xFF0000),
    AMARELO(0xFFFF00),
    PRETO(0x000000),
    BRANCO(0xFFFFFF),
    ROXO(0x800080),
    ROSA(0xFFC0CB);

    private int codigo;

    Cores(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }
}
