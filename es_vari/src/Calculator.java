import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci il primo numero decimale: ");
        double num1 = scanner.nextDouble();
        System.out.println("Inserisci il secondo numero decimale: ");
        double num2 = scanner.nextDouble();
        System.out.println("Inserisci l'operazione da effettuare: ");
        String operazione = scanner.next();
        scanner.close();
        switch (operazione) {
            case "+":
                System.out.println("Risultato: " + (num1 + num2));
                break;
            case "-":
                System.out.println("Risultato: " + (num1 - num2));
                break;
            case "*":
                System.out.println("Risultato: " + (num1 * num2));
                break;
            case "/":
                if (num2 == 0) {
                    System.out.println("Impossibile dividere per zero");
                    break;
                } else {
                    System.out.println("Risultato: " + (num1 / num2));
                }
                break;
            default:
                System.out.println("Operazione non valida");
                break;
        }
    }
}
