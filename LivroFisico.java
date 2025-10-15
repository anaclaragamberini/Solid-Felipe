public class LivroFisico extends Livro {
    private int estoque;

    public LivroFisico(String titulo, String autor, String isbn, double preco, int estoque) {
        super(titulo, autor, isbn, preco);
        this.estoque = estoque;
    }

    public int getEstoque() {
        return estoque;
    }

    public void reduzirEstoque(int quantidade) {
        if (quantidade <= estoque) {
            estoque -= quantidade;
        } else {
            throw new IllegalArgumentException("Estoque insuficiente");
        }
    }

    @Override
    public void infoTipo() {
        System.out.println("Tipo: Livro físico");
    }
}