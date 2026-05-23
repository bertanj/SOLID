package ocp;

public class PagamentoPix implements Pagamento {
    private final String chave;

    public PagamentoPix(String chave) {
        this.chave = chave;
    }

    @Override
    public void processar(double valor) {
        System.out.printf("Pagamento de R$ %.2f via PIX confirmado. Chave: %s%n", valor, chave);
    }
}
