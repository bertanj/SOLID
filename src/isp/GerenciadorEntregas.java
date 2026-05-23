package isp;

public interface GerenciadorEntregas {
    void despachar(int idPedido, String endereco);
    void confirmarEntrega(int idPedido);
}
