public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("João Silva", "joao@email.com");

        LivroFisico livroFisico = new LivroFisico("Clean Code", "Robert C. Martin", "123456", 99.90, 10);

        LivroDigital livroDigital = new LivroDigital("Arquitetura Limpa", "Robert C. Martin", "654321", 59.90, 15.5);

        livroFisico.infoTipo();   // Saída: Tipo: Livro físico
        livroDigital.infoTipo();  // Saída: Tipo: Livro digital

        EstoqueService estoqueService = new EstoqueService();
        PedidoService pedidoService = new PedidoService(estoqueService);
        Pagamento metodoPagamento = new PagamentoCartao();

        try {
            pedidoService.realizarPedido(cliente, livroFisico, 2, metodoPagamento);
            System.out.println("Estoque restante: " + livroFisico.getEstoque());

            System.out.println("\nPedido com livro digital (não usa estoque):");
            Livro livroGenerico = livroDigital;  // Polimorfismo
            double total = livroGenerico.getPreco() * 1;
            metodoPagamento.pagar(total);
        } catch (Exception e) {
            System.out.println("Erro ao realizar pedido: " + e.getMessage());
        }
    }
}