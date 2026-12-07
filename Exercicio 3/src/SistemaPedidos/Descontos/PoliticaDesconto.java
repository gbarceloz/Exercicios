package SistemaPedidos.Descontos;


import java.math.BigDecimal;

@FunctionalInterface
public interface PoliticaDesconto {

    BigDecimal aplicar(BigDecimal valor);
}

