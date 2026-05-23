package isp;

public class ServicoRelatorio implements GeradorRelatorio {
    @Override
    public String gerarRelatorio() {
        return "[Relatorio] Total de pedidos hoje: 42 | Faturamento: R$ 2.350,00";
    }
}
