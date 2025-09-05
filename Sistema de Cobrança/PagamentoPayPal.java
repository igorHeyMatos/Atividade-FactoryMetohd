public class PagamentoPayPal implements Pagamento {
    private String email;

    public PagamentoPayPal(String email) {
        this.email = email;
    }

    @Override
    public String processarPagamento(double valor) {
        if (!validarEmail()) {
            return "E-mail não vinculado ao PayPal!";
        }
        return "Pagamento realizado com sucesso utilizando PayPal no valor de R$" + valor;
    }

    private boolean validarEmail() {
        return email.contains("@") && email.endsWith(".com");
    }
}
