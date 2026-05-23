package dip;

public class WhatsappNotificacao implements Notificacao {
    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[WHATSAPP] Contato: " + destinatario + " | Msg: " + mensagem);
    }
}
