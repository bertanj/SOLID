package srp;

public class PedidoPrinter {
    public void exibir(Pedido pedido) {
        System.out.println("===== Pedido #" + pedido.getId() + " =====");
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Itens:");
        for (String item : pedido.getItens()) {
            System.out.println("  - " + item);
        }
        System.out.printf("Total: R$ %.2f%n", pedido.getTotal());
        System.out.println("==========================");
    }
}
