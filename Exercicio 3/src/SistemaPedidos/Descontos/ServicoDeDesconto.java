package SistemaPedidos.Descontos;

import SistemaPedidos.Pedido.TipoCliente;

import java.math.BigDecimal;

public interface ServicoDeDesconto {

    BigDecimal aplicar(TipoCliente tipoCliente, BigDecimal valor);
}
