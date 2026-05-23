package ocp;

public class PagamentoCartao implements Pagamento {
    private final String numeroCartao;

    public PagamentoCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    @Override
    public void processar(double valor) {
        String mascarado = "****" + numeroCartao.substring(Math.max(0, numeroCartao.length() - 4));
        System.out.printf("Pagamento de R$ %.2f via Cartao %s aprovado.%n", valor, mascarado);
    }
}
