import java.util.Scanner;

public class EsercizioOtto {
    public static void main(String[] args) {
        System.out.println(" ");

        String parola = "wew";
        boolean consecutive = false;

        for (int i = 0; i < parola.length() - 1; i++) {
            char lettera = parola.charAt(i);
            char letteraSuccessiva = parola.charAt(i + 1);
            if (lettera == letteraSuccessiva) {
                consecutive = true;
                break;
            }
        }
        if (consecutive) {
            System.out.println("La parola " + parola + " ha lettere consecutive uguali");
        } else {
            System.out.println("La parola " + parola + " non ha lettere consecutive uguali");
        }

        // input utente
        Scanner scanner = new Scanner(System.in);
        System.out.println("Scrivi una parola: ");
        String parolaUtente = scanner.nextLine();
        scanner.close();
        boolean consecutiveUtente = false;

        for (int i = 0; i < parolaUtente.length() - 1; i++) {
            char lettera = parolaUtente.charAt(i);
            char letteraSuccessiva = parolaUtente.charAt(i + 1);
            if (lettera == letteraSuccessiva) {
                consecutiveUtente = true;
                break;
            }
        }
        if (consecutiveUtente) {
            System.out.println("La parola " + parolaUtente + " ha lettere consecutive uguali");
        } else {
            System.out.println("La parola " + parolaUtente + " non ha lettere consecutive uguali");
        }
    }
}
