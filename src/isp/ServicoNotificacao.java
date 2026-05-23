package isp;

public class ServicoNotificacao implements Notificador {
    @Override
    public void enviarNotificacao(String destinatario, String mensagem) {
        System.out.println("[Notificacao] Para " + destinatario + ": " + mensagem);
    }
}
