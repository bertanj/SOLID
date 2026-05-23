import srp.Pedido;
import srp.PedidoRepository;
import srp.PedidoPrinter;

import ocp.Pagamento;
import ocp.PagamentoCartao;
import ocp.PagamentoPix;
import ocp.PagamentoDinheiro;

import lsp.Produto;
import lsp.Pizza;
import lsp.Hamburguer;
import lsp.Bebida;

import isp.ServicoNotificacao;
import isp.ServicoRelatorio;
import isp.ServicoPedidos;
import isp.ServicoEntregas;

import dip.Notificacao;
import dip.EmailNotificacao;
import dip.SmsNotificacao;
import dip.WhatsappNotificacao;
import dip.SistemaNotificacao;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        demonstrarSRP();
        demonstrarOCP();
        demonstrarLSP();
        demonstrarISP();
        demonstrarDIP();
    }

    private static void cabecalho(String titulo) {
        System.out.println();
        System.out.println("################################################");
        System.out.println("## " + titulo);
        System.out.println("################################################");
    }

    private static void demonstrarSRP() {
        cabecalho("1) Single Responsibility Principle (SRP)");
        Pedido pedido = new Pedido(1, "Mateus");
        pedido.adicionarItem("Pizza Calabresa", 45.00);
        pedido.adicionarItem("Coca-Cola 2L", 12.00);

        PedidoRepository repo = new PedidoRepository();
        repo.salvar(pedido);

        PedidoPrinter printer = new PedidoPrinter();
        printer.exibir(pedido);
    }

    private static void demonstrarOCP() {
        cabecalho("2) Open/Closed Principle (OCP)");
        List<Pagamento> pagamentos = List.of(
                new PagamentoCartao("1234567812345678"),
                new PagamentoPix("mateus@email.com"),
                new PagamentoDinheiro(100.00)
        );
        for (Pagamento p : pagamentos) {
            p.processar(57.00);
        }
    }

    private static void demonstrarLSP() {
        cabecalho("3) Liskov Substitution Principle (LSP)");
        List<Produto> produtos = List.of(
                new Pizza("Margherita", 42.00),
                new Hamburguer("X-Bacon", 28.50, true),
                new Bebida("Suco de Laranja", 8.00, 500)
        );
        for (Produto produto : produtos) {
            System.out.println(produto.descricao());
        }
        double total = produtos.stream().mapToDouble(Produto::getPreco).sum();
        System.out.printf("Total geral: R$ %.2f%n", total);
    }

    private static void demonstrarISP() {
        cabecalho("4) Interface Segregation Principle (ISP)");
        ServicoNotificacao notif = new ServicoNotificacao();
        ServicoRelatorio rel = new ServicoRelatorio();
        ServicoPedidos pedidos = new ServicoPedidos();
        ServicoEntregas entregas = new ServicoEntregas();

        pedidos.criarPedido(101, "Ana");
        pedidos.atualizarStatusPedido(101, "EM PREPARO");
        notif.enviarNotificacao("ana@email.com", "Seu pedido esta em preparo!");
        entregas.despachar(101, "Rua das Flores, 123");
        entregas.confirmarEntrega(101);
        System.out.println(rel.gerarRelatorio());
    }

    private static void demonstrarDIP() {
        cabecalho("5) Dependency Inversion Principle (DIP)");
        Notificacao[] canais = {
                new EmailNotificacao(),
                new SmsNotificacao(),
                new WhatsappNotificacao()
        };
        for (Notificacao canal : canais) {
            SistemaNotificacao sistema = new SistemaNotificacao(canal);
            sistema.notificarCliente("Cliente", "Pedido confirmado!");
        }
    }
}
