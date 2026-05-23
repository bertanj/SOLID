package dip;

public class SistemaNotificacao {
    private final Notificacao notificacao;

    public SistemaNotificacao(Notificacao notificacao) {
        this.notificacao = notificacao;
    }

    public void notificarCliente(String destinatario, String mensagem) {
        notificacao.enviar(destinatario, mensagem);
    }
}
