package SistemaPedidos.Notificacao;


public interface NotificadorPedido {

    void enviarConfirmacao(String destinatario, String mensagem);

}

