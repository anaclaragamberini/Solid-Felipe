public class PedidoService {
    private EstoqueService estoqueService;

    public PedidoService(EstoqueService estoqueService) {
        this.estoqueService = estoqueService;
    }

    public Pedido realizarPedido(Cliente cliente, Livro livro, int quantidade, Pagamento metodoPagamento) {
        if (!estoqueService.verificarDisponibilidade(livro, quantidade)) {
            throw new RuntimeException("Livro fora de estoque.");
        }

        estoqueService.atualizarEstoque(livro, quantidade);
        Pedido pedido = new Pedido(cliente, livro, quantidade);

        double total = pedido.calcularTotal();
        metodoPagamento.pagar(total);

        System.out.println("Pedido realizado com sucesso para " + cliente.getNome());
        return pedido;
    }
}