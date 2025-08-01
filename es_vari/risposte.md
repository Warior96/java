1.1
a - f
b - v
c - v

1.2
a - iii final
b - iv long
c - iii nextLine()

1.3
a - la JVM è l'ambiente di esecuzione dei programmi java. converte il bytecode in codice macchina eseguibile e permette di eseguirli su qualsiasi macchina indipendentemente dal sistema operativo o dall'hardware.
b - tipizzazione forte e statica di java indica che (forte) è obbligatorio dichiarare il tipo di dato di una qualsiasi variabile costante oggetto e il return delle fuznioni, (statica) controllo del codice a compile time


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
        String frutti[] = {"Mela", "Banana", "Arancia"};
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
    }
}

2.4
a - una classe è un contenitore di elementi con le stesse caratteristiche comuni, un oggetto è un'istanza di una classe con valori concreti delle caratteristiche (attributi) della classe
analogia: una classe -> tutti i dipendenti dell'azienda con nome cognome ruolo e stipendio, un oggetto -> Givoanni Storti cassiere 1500
b - il costruttore è una funzione richiamata  in automatico quando viene inizializzato un oggetto e serve ad assegnare i parametri reali dell'oggetto agli attributi della classe tramite i parametri formali del costruttore. in sisntesi, inizializzare i parametri formali della classe
c - incapsulamento significa nascondere attributi o metodi e fornire metodi pubblici per poterli leggere o modificare, utile per proteggere dati e mantenere intergrità dell'oggetto



3.1
public class Libro {
    // a
    private String titolo;
    private String autore;
    private int numeroPagine;

    // b
    public Libro(String titolo, String autore, int numeroPagine) {
        this.titolo = titolo;
        this.autore = autore;
        this.numeroPagine = numeroPagine;
    }

    // c
    public String getTitolo() {
        return titolo;
    }

    public String getAutore() {
        return autore;
    }

    public int getNumeroPagine() {
        return numeroPagine;
    }
}
        // d
public class App {
    public static void main(String[] args) throws Exception {
        Libro libro1 = new Libro("Il mio primo libro", "Davide", 100);
        Libro libro2 = new Libro("Il tuo primo libro", "Gemini", 10);
        System.out.println(libro2.getTitolo());
        System.out.println(libro2.getAutore());
    }
}


3.2
a - normalmente == e il metodo .equals() hanno lo stesso funzionamento ossia confrontano in base al riferiemento di memoria, se uguale return true, se diverso return false (object identity).
è possibile usare l'annotation @override su .equals() sovrascrivendo il comportamento della classe Object  a cui appertiene per avere un confronto prima su riferimenti return true, poi se l'oggetto è nullo or se hanno classi diverse return false, poi, col cast di Object obj nella mia classe, un confronto tra i singoli attributi return true, infine un return false di default (object equality).
b - 
public class Audiolibro extends Libro {
    private int durataMinuti;
    public Audiolibro(String titolo, String autore, int numeroPagine, int durataMinuti) {
        super(titolo, autore, numeroPagine);
        this.durataMinuti = durataMinuti;
    }
}

3.3
la memoria stack serve per gestire variabili primitive, riferiemnti di oggetti e esecuzione metodi con una struttura lifo, ultimo metodo chiamato è il primo a terminare
memoria stack contiene: variabili e parametri dei metodi, riferimenti agli oggetti, funzioni
la memoria heap serve per allocare memoria dinamica oggetti, non segue lifo, struttura simile a json, quando non c'è piu utilizzo di un oggetto viene eliminato dal garbage collector per liberare memoria
la memoria heap contiene solo oggetti



esercizio 1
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




esercizio 3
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
