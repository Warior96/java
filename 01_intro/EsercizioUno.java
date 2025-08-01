import java.util.Scanner;

public class EsercizioUno {
    public static void main(String[] args) {
        System.out.println(" ");
        int a;
        Scanner scanner = new Scanner(System.in); // creazione obj scanner
        System.out.println("Scrivi un numero:");
        a = scanner.nextInt(); // leggi intero
        scanner.close(); // chiudere lo scanner per rilasciare risorse
        if (a % 2 == 0) {
            System.out.println("Il numero " + a + " è pari");
        } else if (a % 2 != 0) {
            System.out.println("Il numero " + a + " è dispari");
        } else {
            // non entra mai nell'else perche se non è un int da errore
            System.out.println("Non hai inserito un numero");
        }
    }
}