public class TestConto {
    public static void main(String[] args) {
        ContoBancario conto = new ContoBancario(100.0);
        conto.saldo();
        conto.deposita(50.0);
        conto.saldo();
        if (conto.preleva(30)) {
            System.out.println("prelievo avvenuto con successo");
        } else {
            System.out.println("prelievo fallito");
        }
        conto.saldo();
        if (conto.preleva(200)) {
            System.out.println("prelievo avvenuto con successo");
        } else {
            System.out.println("prelievo fallito");
        }

    }
}
