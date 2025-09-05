public class PagamentoCartaoCredito implements Pagamento {
    private String numeroCartao;

    public PagamentoCartaoCredito(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    @Override
    public String processarPagamento(double valor) {
        if (!validarCartao()) {
            return "Número do cartão inválido!";
        }
        return "Pagamento realizado com sucesso utilizando cartão de crédito no valor de R$" + valor;
    }

    private boolean validarCartao() {
        return numeroCartao.length() == 16;
    }
}
