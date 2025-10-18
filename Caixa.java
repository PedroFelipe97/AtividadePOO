import java.util.ArrayList;
import java.util.List;

public class Caixa {
    private List<Vendavel> itens;
    public Caixa() {
        itens = new ArrayList<>();
    }
    public void adicionarItem(Vendavel item) {
        itens.add(item);
    }
    public double calcularTotal() {
        double total = 0;
        for (Vendavel v : itens) {
            total += v.precoVenda();
        }
        return total;
    }
    public void exibirItens() {
        for (Vendavel v : itens) {
            System.out.println(v);
        }
        System.out.println("Total: R$" + calcularTotal());
    }
}