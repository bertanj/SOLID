package isp;

public class ServicoPedidos implements GerenciadorPedidos {
    @Override
    public void criarPedido(int id, String cliente) {
        System.out.println("[Pedidos] Pedido #" + id + " criado para " + cliente);
    }

    @Override
    public void atualizarStatusPedido(int id, String status) {
        System.out.println("[Pedidos] Pedido #" + id + " agora esta: " + status);
    }
}
