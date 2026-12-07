package SistemaPedidos.Pedido;

import SistemaPedidos.Descontos.PoliticaDesconto;
import SistemaPedidos.Descontos.ServicoDeDesconto;
import SistemaPedidos.Pedido.TipoCliente;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

public class CalculadoraDesconto implements ServicoDeDesconto {

    private final Map<TipoCliente, PoliticaDesconto> politicas;

    public CalculadoraDesconto(
            Map<TipoCliente, PoliticaDesconto> politicas) {

        this.politicas = Map.copyOf(politicas);
    }

    @Override
    public BigDecimal aplicar(
            TipoCliente tipoCliente,
            BigDecimal valor) {

        PoliticaDesconto politica = politicas.get(tipoCliente);

        if (politica == null) {
            return valor.setScale(2, RoundingMode.HALF_UP);
        }

        return politica.aplicar(valor)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
