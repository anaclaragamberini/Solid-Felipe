public class EstoqueService {

    public boolean verificarDisponibilidade(Livro livro, int quantidade) {
        if (livro instanceof LivroFisico) {
            LivroFisico livroFisico = (LivroFisico) livro;
            return livroFisico.getEstoque() >= quantidade;
        }
        // Livros digitais ou outros não usam estoque
        return true;
    }

    public void atualizarEstoque(Livro livro, int quantidadeVendida) {
        if (livro instanceof LivroFisico) {
            LivroFisico livroFisico = (LivroFisico) livro;
            livroFisico.reduzirEstoque(quantidadeVendida);
        }
        // Livros digitais não precisam de atualização de estoque
    }
}