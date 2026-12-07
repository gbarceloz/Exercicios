package SistemaPedidos;


import SistemaPedidos.Descontos.ServicoDeDesconto;
import SistemaPedidos.Notificacao.NotificadorPedido;
import SistemaPedidos.Pedido.Pedido;
import SistemaPedidos.Persistencia.RepositorioPedido;

import java.math.BigDecimal;

public class ProcessadorDePedidos {

    private final RepositorioPedido repositorio;
    private final NotificadorPedido notificador;
    private final ServicoDeDesconto servicoDesconto;

    public ProcessadorDePedidos(
            RepositorioPedido repositorio,
            NotificadorPedido notificador,
            ServicoDeDesconto servicoDesconto) {

        this.repositorio = repositorio;
        this.notificador = notificador;
        this.servicoDesconto = servicoDesconto;
    }

    public void processar(Pedido pedido) {

        BigDecimal valorTotal = pedido.calcularTotal();

        BigDecimal valorFinal = servicoDesconto.aplicar(
                pedido.getTipoCliente(),
                valorTotal
        );

        pedido.setValorFinal(valorFinal);

        repositorio.salvar(pedido);

        String mensagem = "Pedido confirmado no valor de R$ "
                + valorFinal.toPlainString();

        notificador.enviarConfirmacao(
                pedido.getEmailCliente(),
                mensagem
        );
    }
}

