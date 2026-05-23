package isp;

public interface GerenciadorPedidos {
    void criarPedido(int id, String cliente);
    void atualizarStatusPedido(int id, String status);
}
