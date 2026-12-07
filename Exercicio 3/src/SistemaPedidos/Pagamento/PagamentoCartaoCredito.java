package SistemaPedidos.Pagamento;


public interface PagamentoCartaoCredito {

    void processarCartaoCredito(String numeroCartao, int parcelas);

}

