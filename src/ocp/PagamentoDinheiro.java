package ocp;

public class PagamentoDinheiro implements Pagamento {
    private final double valorRecebido;

    public PagamentoDinheiro(double valorRecebido) {
        this.valorRecebido = valorRecebido;
    }

    @Override
    public void processar(double valor) {
        double troco = valorRecebido - valor;
        System.out.printf("Pagamento de R$ %.2f em dinheiro recebido. Troco: R$ %.2f%n", valor, troco);
    }
}
