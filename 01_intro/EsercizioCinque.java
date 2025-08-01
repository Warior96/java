import java.util.Scanner;

public class EsercizioCinque {
    public static void main(String[] args) {
        System.out.println(" ");

        int a;
        Scanner scanner = new Scanner(System.in); // creazione obj scanner
        System.out.print("Scrivi la lunghezza dell'array tramite un numero intero: ");
        a = scanner.nextInt(); // leggi intero
        int[] array = new int[a];
        int num;
        for (int i = 0; i < array.length; i++) {
            System.out.print("Scrivi un numero dell'array: ");
            num = scanner.nextInt(); // leggi intero
            array[i] = num;
        }
        scanner.close(); // chiudere lo scanner per rilasciare risorse

        int somma = 0;
        for (int i = 0; i < array.length; i++) {
            somma += array[i];
        }

        System.out.println("La somma dei numeri dell'array è " + somma);
    }
}
