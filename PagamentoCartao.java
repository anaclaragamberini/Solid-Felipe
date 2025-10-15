public class PagamentoCartao implements Pagamento, Autenticavel, Autorizavel {
    @Override
    public void autenticar() {
        System.out.println("Autenticando cartão...");
    }

    @Override
    public void autorizar() {
        System.out.println("Autorizando transação com cartão...");
    }

    @Override
    public void pagar(double valor) {
        autenticar();
        autorizar();
        System.out.println("Pagamento de R$" + valor + " realizado com cartão.");
    }
}