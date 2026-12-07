package SistemaPedidos.Persistencia;


import SistemaPedidos.Pedido.Pedido;

public class BancoDeDadosMySQL implements RepositorioPedido {

    @Override
    public void salvar(Pedido pedido) {

        System.out.println("Salvando pedido no MySQL...");

    }
}
