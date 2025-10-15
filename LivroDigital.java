public class LivroDigital extends Livro {
    private double tamanhoEmMB;

    public LivroDigital(String titulo, String autor, String isbn, double preco, double tamanhoEmMB) {
        super(titulo, autor, isbn, preco);
        this.tamanhoEmMB = tamanhoEmMB;
    }

    public double getTamanhoEmMB() {
        return tamanhoEmMB;
    }

    @Override
    public void infoTipo() {
        System.out.println("Tipo: Livro digital");
    }
}
