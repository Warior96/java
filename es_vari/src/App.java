import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        // 1.4
        int eta;
        eta = 25;
        String nome;
        nome = "Davide";
        System.out.println("Ciao, mi chiamo " + nome + " e ho " + eta + " anni.");

        // 2.1
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci un numero intero: ");
        int nInt = scanner.nextInt();
        scanner.close();
        if (nInt % 2 == 0) {
            System.out.println("Il numero è pari");
        } else if (nInt % 2 != 0) {
            System.out.println("Il numero è dispari");
        }

        // 2.2
        // a
        String[] frutti = { "Mela", "Banana", "Arancia" };
        // b
        for (String frutto : frutti) {
            System.out.println(frutto);
        }
        // c
        System.out.println(frutti.length);

        // 2.3
        String frase = " Programmazione Java è divertente! ";
        // a
        System.out.println(frase.length());
        // b
        System.out.println(frase.toUpperCase());
        // c
        System.out.println(frase.trim());
        // d
        System.out.println(frase.charAt(5));

        // 3.1
        // d
        Libro libro1 = new Libro("Il mio primo libro", "Davide", 100);
        Libro libro2 = new Libro("Il tuo primo libro", "Gemini", 10);
        System.out.println(libro1.getTitolo());
        System.out.println(libro1.getAutore());
        System.out.println(libro2.getTitolo());
        System.out.println(libro2.getAutore());
    }
}
