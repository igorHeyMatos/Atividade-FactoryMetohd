public class PagamentoApplePay implements Pagamento {
    @Override
    public String processarPagamento(double valor) {
        return "Pagamento realizado com sucesso utilizando ApplePay no valor de R$" + valor;
    }
}