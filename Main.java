public class Main {
    public static void main(String[] args) {
        Alimento arroz = new Alimento("Arroz", 20.0, 5.0);
        Alimento feijao = new Alimento("Feijão", 12.0, 2.0);
        Bebida suco = new Bebida("Suco", 8.0, false);
        Bebida cerveja = new Bebida("Cerveja", 10.0, true);
        Caixa caixa = new Caixa();
        caixa.adicionarItem(arroz);
        caixa.adicionarItem(feijao);
        caixa.adicionarItem(suco);
        caixa.adicionarItem(cerveja);
        caixa.exibirItens();
    }
}