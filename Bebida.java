public class Bebida extends Produto implements Vendavel {
    private boolean alcoolica;
    public Bebida(String nome, double preco, boolean alcoolica) {
        super(nome, preco);
        this.alcoolica = alcoolica;
    }
    public boolean isAlcoolica() { return alcoolica; }
    public void setAlcoolica(boolean alcoolica) { this.alcoolica = alcoolica; }
    @Override
    public double calcularDesconto() {
        return alcoolica ? getPreco() * 0.02 : getPreco() * 0.10;
    }
    @Override
    public double precoVenda() {
        return getPreco() - calcularDesconto();
    }
    @Override
    public String toString() {
        return getNome() + " - R$" + precoVenda();
    }
}