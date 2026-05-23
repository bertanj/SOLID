package lsp;

public class Pizza extends Produto {
    private final String sabor;

    public Pizza(String sabor, double preco) {
        super("Pizza " + sabor, preco);
        this.sabor = sabor;
    }

    @Override
    public String descricao() {
        return String.format("Pizza sabor %s - R$ %.2f", sabor, preco);
    }
}
