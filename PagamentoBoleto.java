public class PagamentoBoleto implements Pagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("Gerando boleto para pagamento de R$" + valor);
    }
}