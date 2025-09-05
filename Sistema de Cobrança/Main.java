public class Main {
    public static void main(String[] args) {
        PagamentoService service = new PagamentoService();

        String testeCartaoCredito = service.processarPagamento(new FactoryCartaoCredito("1234567812345678"), 275.56);
        System.out.println(testeCartaoCredito);

        String testePaypal = service.processarPagamento(new FactoryPayPal("usuario@email.com"), 75.67);
        System.out.println(testePaypal);

        String testeCriptomoeda = service.processarPagamento(new FactoryCriptomoeda(700.00), 235.00);
        System.out.println(testeCriptomoeda);

        String testeErroCartao = service.processarPagamento(new FactoryCartaoCredito("123"), 200.00);
        System.out.println(testeErroCartao);

        String testeApplePay = service.processarPagamento(new FactoryApplePay(), 150.00);
        System.out.println(testeApplePay);
    }
}