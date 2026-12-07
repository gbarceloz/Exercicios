package SistemaPedidos.Pedido;

import SistemaPedidos.Pedido.TipoCliente;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Pedido {

    private final TipoCliente tipoCliente;
    private final String emailCliente;

    private final List<BigDecimal> itens = new ArrayList<>();

    private BigDecimal valorFinal = BigDecimal.ZERO;

    public Pedido(TipoCliente tipoCliente, String emailCliente) {
        this.tipoCliente = Objects.requireNonNull(tipoCliente);
        this.emailCliente = Objects.requireNonNull(emailCliente);
    }

    public void adicionarItem(BigDecimal preco) {
        itens.add(Objects.requireNonNull(preco));
    }

    public BigDecimal calcularTotal() {

        BigDecimal soma = BigDecimal.ZERO;

        for (BigDecimal preco : itens) {
            soma = soma.add(preco);
        }

        return soma.add(calcularFrete());
    }

    public BigDecimal calcularFrete() {
        return new BigDecimal("25.00");
    }

    public TipoCliente getTipoCliente() {
        return tipoCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public BigDecimal getValorFinal() {
        return valorFinal;
    }

    public void setValorFinal(BigDecimal valorFinal) {
        this.valorFinal = Objects.requireNonNull(valorFinal);
    }

    public List<BigDecimal> getItens() {
        return List.copyOf(itens);
    }
}
