public class PagamentoCriptomoeda implements Pagamento {
    private double saldoCarteira;

    public PagamentoCriptomoeda(double saldoCarteira) {
        this.saldoCarteira = saldoCarteira;
    }

    @Override
    public String processarPagamento(double valor) {
        if (!validarSaldo(valor)) {
            return "Saldo insuficiente na carteira!";
        }
        return "Pagamento realizado com sucesso utilizando Criptomoeda no valor de R$" + valor;
    }

    private boolean validarSaldo(double valor) {
        return saldoCarteira >= valor;
    }
}
