package lsp;

public class Bebida extends Produto {
    private final int volumeMl;

    public Bebida(String nome, double preco, int volumeMl) {
        super(nome, preco);
        this.volumeMl = volumeMl;
    }

    @Override
    public String descricao() {
        return String.format("Bebida %s %dml - R$ %.2f", nome, volumeMl, preco);
    }
}
