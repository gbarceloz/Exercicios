package SistemaPedidos;


import SistemaPedidos.Descontos.CalculadoraDesconto;
import SistemaPedidos.Descontos.PoliticaDesconto;
import SistemaPedidos.Descontos.ServicoDeDesconto;
import SistemaPedidos.Notificacao.NotificadorPedido;
import SistemaPedidos.Notificacao.ServicoEmailSMTP;
import SistemaPedidos.Pedido.Pedido;
import SistemaPedidos.Pedido.PedidoDigital;
import SistemaPedidos.Pedido.TipoCliente;
import SistemaPedidos.Persistencia.BancoDeDadosMySQL;
import SistemaPedidos.Persistencia.RepositorioPedido;

import java.math.BigDecimal;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        // Configuração das políticas de desconto
        Map<TipoCliente, PoliticaDesconto> politicas = Map.of(

                TipoCliente.COMUM,
                valor -> valor.multiply(new BigDecimal("0.95")),

                TipoCliente.VIP,
                valor -> valor.multiply(new BigDecimal("0.80")),

                TipoCliente.FUNCIONARIO,
                valor -> valor.multiply(new BigDecimal("0.50"))
        );

        // Instanciando as dependências
        RepositorioPedido repositorio = new BancoDeDadosMySQL();

        NotificadorPedido notificador = new ServicoEmailSMTP();

        ServicoDeDesconto descontos =
                new CalculadoraDesconto(politicas);

        // Injetando as dependências no processador
        ProcessadorDePedidos processador =
                new ProcessadorDePedidos(
                        repositorio,
                        notificador,
                        descontos
                );

        // Primeiro pedido: cliente VIP
        Pedido pedido1 = new Pedido(
                TipoCliente.VIP,
                "ana@email.com"
        );

        pedido1.adicionarItem(new BigDecimal("100.00"));

        processador.processar(pedido1);

        System.out.println("--------------------------");

        // Segundo pedido: produto digital
        Pedido pedido2 = new PedidoDigital(
                TipoCliente.COMUM,
                "carlos@email.com"
        );

        pedido2.adicionarItem(new BigDecimal("50.00"));

        processador.processar(pedido2);
    }
}

