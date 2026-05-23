package srp;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final int id;
    private final String cliente;
    private final List<String> itens = new ArrayList<>();
    private double total;

    public Pedido(int id, String cliente) {
        this.id = id;
        this.cliente = cliente;
    }

    public void adicionarItem(String item, double preco) {
        itens.add(item);
        total += preco;
    }

    public int getId() { return id; }
    public String getCliente() { return cliente; }
    public List<String> getItens() { return itens; }
    public double getTotal() { return total; }
}
