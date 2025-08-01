public class ContoBancario {
    private double saldo;

    public ContoBancario(double saldoIniziale) {
        if (saldoIniziale >= 0) {
            this.saldo = saldoIniziale;
        } else {
            this.saldo = 0;
        }
    }

    public void deposita(double importo) {
        if (importo > 0) {
            this.saldo += importo;
        } else {
            System.out.println("Non è possibile depositare un importo negativo");
        }
    }

    public boolean preleva(double importo) {
        if (importo > 0 && importo <= this.saldo) {
            this.saldo -= importo;
            return true;
        } else {
            System.out.println("Non è possibile prelevare un importo maggiore del saldo");
            return false;
        }
    }

    public void saldo() {
        System.out.println("Il tuo saldo è " + this.saldo);
    }

    public double getSaldo() {
        return saldo;
    }

    // public void setSaldo(double saldo) {
    // this.saldo = saldo;
    // }

}
