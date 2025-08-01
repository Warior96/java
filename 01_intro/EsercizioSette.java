import java.util.Scanner;

public class EsercizioSette {
    public static void main(String[] args) {
        System.out.println(" ");

        // case sentitive
        String parola = "Weeew";
        String parolaInvertita = "";
        char lettera;
        for (int i = 0; i < parola.length(); i++) {
            lettera = parola.charAt(i);
            parolaInvertita = lettera + parolaInvertita;
        }
        // System.out.println(parolaInvertita);
        if (parola.equals(parolaInvertita)) {
            System.out.println("La parola " + parola + " è palindroma (case sensitive)");
        } else {
            System.out.println("La parola " + parola + " non è palindroma (case sensitive)");

        }

        // case insensitive
        String parola2 = "Weeew";
        String parolaInvertita2 = "";
        char lettera2;
        for (int i = 0; i < parola2.length(); i++) {
            lettera2 = parola2.charAt(i);
            parolaInvertita2 = lettera2 + parolaInvertita2;
        }
        // System.out.println(parolaInvertita);
        if (parola2.equalsIgnoreCase(parolaInvertita2)) {
            System.out.println("La parola " + parola2 + " è palindroma (case insensitive)");
        } else {
            System.out.println("La parola " + parola2 + " non è palindroma (case insensitive)");
        }

        // input utente parola
        // case insensitive
        Scanner scanner = new Scanner(System.in); // creazione obj scanner
        System.out.println("Scrivi una parola:");
        String parolaUtente = scanner.nextLine(); // leggi stringa
        String parolaInvertitaUtente = "";
        char letteraUtente;
        for (int i = 0; i < parolaUtente.length(); i++) {
            letteraUtente = parolaUtente.charAt(i);
            parolaInvertitaUtente = letteraUtente + parolaInvertitaUtente;
        }
        // System.out.println(parolaInvertita);
        if (parolaUtente.equalsIgnoreCase(parolaInvertitaUtente)) {
            System.out.println("La parola " + parolaUtente + " è palindroma (case insensitive)");
        } else {
            System.out.println("La parola " + parolaUtente + " non è palindroma (case insensitive)");
        }

        // input utente frase
        // case insensitive
        System.out.println("Scrivi una frase:");
        String fraseUtente = scanner.nextLine();
        String fraseUtenteNoSpazi = fraseUtente.replace(" ", "");
        scanner.close();
        String fraseInvertitaUtente = "";
        char letteraUtente1;
        for (int i = 0; i < fraseUtenteNoSpazi.length(); i++) {
            letteraUtente1 = fraseUtenteNoSpazi.charAt(i);
            fraseInvertitaUtente = letteraUtente1 + fraseInvertitaUtente;
        }
        // System.out.println(fraseInvertita);
        if (fraseUtenteNoSpazi.equalsIgnoreCase(fraseInvertitaUtente)) {
            System.out.println("La frase " + fraseUtente + " è palindroma (case insensitive)");
        } else {
            System.out.println("La frase " + fraseUtente + " non è palindroma (case insensitive)");
        }

    }
}
