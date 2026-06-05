public class CafeFactory {

    public static Cafe criarCafe(String tipo) {

        if (tipo.equalsIgnoreCase("espresso")) {
            return new Espresso();
        }

        if (tipo.equalsIgnoreCase("cappuccino")) {
            return new Cappuccino();
        }

        return null;
    }
}