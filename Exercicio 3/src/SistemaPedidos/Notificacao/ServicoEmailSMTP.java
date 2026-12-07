package SistemaPedidos.Notificacao;


public class ServicoEmailSMTP implements NotificadorPedido {

    @Override
    public void enviarConfirmacao(
            String destinatario,
            String mensagem) {

        System.out.println(
                "Enviando e-mail SMTP para "
                        + destinatario
                        + ": "
                        + mensagem
        );
    }
}

