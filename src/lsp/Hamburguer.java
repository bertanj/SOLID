package lsp;

public class Hamburguer extends Produto {
    private final boolean comQueijo;

    public Hamburguer(String nome, double preco, boolean comQueijo) {
        super(nome, preco);
        this.comQueijo = comQueijo;
    }

    @Override
    public String descricao() {
        String extra = comQueijo ? " com queijo" : "";
        return String.format("Hamburguer %s%s - R$ %.2f", nome, extra, preco);
    }
}
