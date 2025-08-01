SEZIONE 1: FACILE (Totale 30 Punti)

Domanda 1.1 (Vero/Falso - 6 punti)
Indica se le seguenti affermazioni sono Vere (V) o False (F):
a) Java è un linguaggio interpretato, non compilato.
b) La JVM (Java Virtual Machine) rende Java indipendente dalla piattaforma.
c) Il metodo main deve essere dichiarato come public static void main(String[] args).



Domanda 1.2 (Risposta Multipla - 6 punti)
Scegli l'opzione corretta:
a) Quale parola chiave si usa per definire una costante in Java?
i) const
ii) static
iii) final
iv) var

b) Quale tipo di dato useresti per memorizzare un numero intero molto grande, nell'ordine dei miliardi?
i) byte
ii) short
iii) int
iv) long

c) Quale metodo della classe Scanner useresti per leggere un'intera riga di testo inserita dall'utente?
i) nextInt()
ii) nextDouble()
iii) nextLine()
iv) next()



Domanda 1.3 (Definizioni - 8 punti)
Spiega brevemente i seguenti concetti:
a) Cos'è la JVM e qual è il suo ruolo principale? (4 punti)
b) Cosa significa che Java ha una tipizzazione "forte" e "statica"? (4 punti)



Domanda 1.4 (Sintassi Base - 10 punti)
Scrivi un semplice programma Java che:
Dichiari una variabile intera eta e le assegni il valore 25.
Dichiari una variabile stringa nome e le assegni il tuo nome.
Stampi a console la frase: "Ciao, mi chiamo [nome] e ho [eta] anni." (sostituendo i valori delle variabili).






SEZIONE 2: MEDIO (Totale 40 Punti)
Domanda 2.1 (Input Utente e Condizioni - 10 punti)
Scrivi un programma Java che:
Chieda all'utente di inserire un numero intero utilizzando la classe Scanner.
Verifichi se il numero è pari o dispari.
Stampi a console "Il numero è pari" oppure "Il numero è dispari".
Ricorda di chiudere lo Scanner.

Domanda 2.2 (Array e Cicli - 10 punti)
a) Dichiara e inizializza un array di stringhe chiamato frutti contenente i valori: "Mela", "Banana", "Arancia". (3 punti)
b) Utilizzando un ciclo for-each, stampa ogni elemento dell'array frutti su una nuova riga. (4 punti)
c) Stampa la lunghezza (numero di elementi) dell'array. (3 punti)

Domanda 2.3 (Metodi String - 8 punti)
Data la stringa String frase = " Programmazione Java è divertente! ";
a) Stampa la lunghezza della stringa (inclusi gli spazi).
b) Stampa la stringa convertita tutta in maiuscolo.
c) Stampa la stringa rimuovendo gli spazi bianchi all'inizio e alla fine.
d) Stampa il carattere che si trova all'indice 5.

Domanda 2.4 (Concetti OOP Base - 12 punti)
Spiega brevemente:
a) Cos'è una classe e cos'è un oggetto in Java? Fornisci un'analogia. (4 punti)
b) Qual è lo scopo principale di un costruttore in una classe Java? (4 punti)
c) Cosa significa il termine "incapsulamento" nella programmazione orientata agli oggetti? (4 punti)




SEZIONE 3: DIFFICILE (Totale 30 Punti)
Domanda 3.1 (Creazione Classe e Oggetti - 12 punti)
a) Crea una classe Libro con i seguenti attributi privati: titolo (String), autore (String) e numeroPagine (int). (3 punti)
b) Implementa un costruttore pubblico per la classe Libro che accetti titolo, autore e numero di pagine come parametri e inizializzi gli attributi corrispondenti. (3 punti)
c) Implementa i metodi public getter per tutti e tre gli attributi (getTitolo(), getAutore(), getNumeroPagine()). (3 punti)
d) Nel metodo main di un'altra classe, crea due oggetti Libro con dati a tua scelta e stampa il titolo e l'autore del secondo libro utilizzando i getter. (3 punti)

Domanda 3.2 (Ereditarietà e Override - 10 punti)
a) Spiega la differenza tra usare == e il metodo .equals() per confrontare due oggetti in Java. Quando è necessario sovrascrivere (@Override) il metodo equals()? (5 punti)
b) Considera la classe Libro dell'esercizio precedente. Immagina di creare una sottoclasse Audiolibro che estende Libro e aggiunge un attributo privato durataMinuti (int). Scrivi il costruttore per Audiolibro che accetti titolo, autore, numero pagine e durata, richiamando il costruttore della superclasse Libro per inizializzare gli attributi ereditati. (5 punti)

Domanda 3.3 (Scope e Memoria - 8 punti)
Descrivi brevemente la differenza tra la memoria Stack e la memoria Heap in Java, specificando cosa viene tipicamente memorizzato in ciascuna area durante l'esecuzione di un programma.






Esercizi di Codifica Java

Istruzioni: Scrivi il codice Java necessario per risolvere i seguenti problemi. Crea una classe eseguibile (con un metodo main) per testare le tue soluzioni, a meno che non sia specificato diversamente (come nell'esercizio 3 dove devi creare una classe specifica).

Esercizio 1: FACILE (Calcolatrice Semplice)

Obiettivo: Creare un programma che legga due numeri decimali (double) e un operatore matematico (char: '+', '-', '*', '/') dall'utente.
Requisiti:
Utilizza la classe Scanner per leggere i due numeri e l'operatore. Potresti leggere l'operatore come una stringa e poi estrarre il primo carattere.
Utilizza una struttura if-else if-else o uno switch per determinare quale operazione eseguire in base all'operatore inserito.
Esegui l'operazione appropriata (somma, sottrazione, moltiplicazione, divisione).
Stampa il risultato dell'operazione a console in un formato chiaro (es. "Risultato: 15.5").
Bonus: Gestisci il caso della divisione per zero stampando un messaggio di errore appropriato invece di far crashare il programma.

Esercizio 2: MEDIO (Contatore Vocali)
Obiettivo: Creare un programma che legga una frase (una stringa) inserita dall'utente e conti quante vocali (a, e, i, o, u) sono presenti, ignorando la differenza tra maiuscole e minuscole.
Requisiti:
Utilizza la classe Scanner per leggere l'intera frase dall'utente (nextLine()).
Inizializza una variabile contatore a zero.
Itera attraverso ogni carattere della stringa inserita. Un modo è usare un ciclo for e il metodo charAt(index).
Per ogni carattere, convertilo in minuscolo (usando Character.toLowerCase() o convertendo prima l'intera stringa in minuscolo con toLowerCase()) per semplificare il confronto.
Controlla se il carattere corrente (in minuscolo) è una delle vocali ('a', 'e', 'i', 'o', 'u').
Se è una vocale, incrementa il contatore.
Alla fine del ciclo, stampa il numero totale di vocali trovate (es. "Nella frase sono presenti 12 vocali.").

Esercizio 3: DIFFICILE (Gestione Conto Bancario)
Obiettivo: Creare una classe ContoBancario che rappresenti un semplice conto bancario con operazioni di deposito e prelievo.
Requisiti:
Crea una classe ContoBancario:
Deve avere un attributo privato saldo di tipo double per memorizzare il saldo del conto.
Deve avere un costruttore pubblico che accetti un saldoIniziale (double) e imposti l'attributo saldo. Assicurati che il saldo iniziale non possa essere negativo (se lo è, imposta il saldo a 0).
Deve avere un metodo pubblico deposita(double importo) che aggiunga l'importo specificato al saldo. L'importo depositato non può essere negativo. Se l'importo è negativo, il metodo non dovrebbe fare nulla o stampare un messaggio di errore.
Deve avere un metodo pubblico preleva(double importo) che sottragga l'importo specificato dal saldo. Il prelievo è possibile solo se l'importo è positivo e se c'è abbastanza saldo disponibile (importo <= saldo). Se il prelievo non è possibile (importo negativo o saldo insufficiente), il metodo non dovrebbe modificare il saldo e dovrebbe restituire false. Se il prelievo va a buon fine, dovrebbe modificare il saldo e restituire true.
Deve avere un metodo pubblico getSaldo() che restituisca il saldo corrente (double).
Crea una classe TestConto (o usa la tua classe App) con un metodo main:
Crea un oggetto ContoBancario con un saldo iniziale (es. 100.0).
Stampa il saldo iniziale usando getSaldo().
Effettua un deposito (es. 50.0) usando deposita().
Stampa il nuovo saldo.
Tenta un prelievo valido (es. 30.0) usando preleva(). Controlla il valore restituito e stampa il saldo aggiornato.
Tenta un prelievo non valido (es. 200.0, superiore al saldo) usando preleva(). Controlla il valore restituito e stampa un messaggio appropriato e il saldo (che non dovrebbe essere cambiato).
