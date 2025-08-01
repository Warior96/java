import java.util.Scanner;

public class VocalCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci una frase: ");
        String frase = scanner.nextLine();
        scanner.close();
        int counter = 0;
        String fraseLow = frase.toLowerCase();
        for (int i = 0; i < frase.length(); i++) {
            switch (fraseLow.charAt(i)) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    counter++;
                    break;
                default:
                    break;
            }
        }
        if (counter > 0) {
            System.out.println("Nella frase - " + frase + " - ci sono " + counter + " vocali.");
        } else {
            System.out.println("Non ci sono vocali in questa frase");
        }
    }
}
