public class Configuracao {

    private static Configuracao instancia;

    private Configuracao() {
    }

    public static Configuracao getInstancia() {

        if (instancia == null) {
            instancia = new Configuracao();
        }

        return instancia;
    }

    public void mostrarMensagem() {
        System.out.println("Sistema da cafeteria iniciado.");
    }
}