public class Alimento extends Produto implements Vendavel {
    private double peso;
    public Alimento(String nome, double preco, double peso) {
        super(nome, preco);
        this.peso = peso;
    }
    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }
    @Override
    public double calcularDesconto() {
        return getPreco() * 0.05;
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