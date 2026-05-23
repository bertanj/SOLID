package isp;

public class ServicoEntregas implements GerenciadorEntregas {
    @Override
    public void despachar(int idPedido, String endereco) {
        System.out.println("[Entregas] Pedido #" + idPedido + " despachado para " + endereco);
    }

    @Override
    public void confirmarEntrega(int idPedido) {
        System.out.println("[Entregas] Pedido #" + idPedido + " entregue com sucesso.");
    }
}
