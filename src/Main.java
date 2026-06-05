public class Main {

    public static void main(String[] args) {

        // Singleton
        Configuracao config = Configuracao.getInstancia();
        config.mostrarMensagem();

        // Factory
        Cafe cafe = CafeFactory.criarCafe("espresso");
        cafe.preparar();

        // Strategy
        PagamentoStrategy pagamento = new PixPagamento();
        pagamento.pagar(15.90);
    }
}