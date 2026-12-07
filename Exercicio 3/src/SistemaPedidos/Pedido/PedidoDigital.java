package SistemaPedidos.Pedido;


import java.math.BigDecimal;

public class PedidoDigital extends Pedido {

    public PedidoDigital(TipoCliente tipoCliente, String emailCliente) {
        super(tipoCliente, emailCliente);
    }

    @Override
    public BigDecimal calcularFrete() {
        return BigDecimal.ZERO;
    }
}

