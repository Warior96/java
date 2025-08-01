1 - Creare classe "Person" e classi figlie applicandole ad un dominio ben preciso (scuola, pubblica amministrazione ecc ecc)


2- Esercizio del ristorante:
- creare una classe Restaurant
    attributi
    name
    dishes → Array di oggetti di classe Dish
    drinks → Array di oggetti di classe Drink
    metodi
    stampamenu → Ciclare prima i piatti stampando nome e prezzo, poi ripetere la stessa
    cosa con i drink
    creare una classe Dish con
    attributi
    nome
    prezzo
    ( opzionale ) ingredienti
    metodi
    getter e setter
- creare una classe Drink con
    attributi
    nome
    prezzo
    metodi
    getter e setter



3 - esercizio Jeeg Robot - java-object-composition
**Obiettivo:**
Progettare e implementare in Java un sistema per rappresentare il robot Jeeg Robot, utilizzando i concetti di ereditarietà, classi astratte, interfacce e object composition.

**Requisiti:**
1.  **Classi Astratte:**
    * Definire due classi astratte, `LowerBody` e `UpperBody`, per rappresentare rispettivamente la parte inferiore e superiore del robot.
    * La classe `LowerBody` deve avere un attributo `lower_body_side` (String) e un metodo astratto `low_attack()`.
    * La classe `UpperBody` deve avere un attributo `upper_body_side` (String) e due metodi astratti `upper_attack()` e `defence()`.
    * Creare i costruttori per entrambe le classi astratte che inizializzino i rispettivi attributi.

2.  **Interfaccia:**
    * Definire un'interfaccia chiamata `Move` che dichiari i seguenti metodi: `forward()`, `back()`, `left()`, `right()`, `jump()`, e `run()`.

3.  **Classi Concrete:**
    * Creare le seguenti classi concrete che estendano le classi astratte e/o implementino l'interfaccia `Move`:
        * `Engine`: estende `LowerBody` e implementa il metodo `low_attack()`.
        * `Leg`: estende `LowerBody`, implementa l'interfaccia `Move` e ha un attributo `material` (String). Implementa tutti i metodi di `Move` e `low_attack()`.
        * `Wing`: estende `UpperBody` e implementa l'interfaccia `Move`. Implementa tutti i metodi di `Move`, `upper_attack()` e `defence()`.
    * Creare i costruttori per ciascuna classe concreta, gestendo l'inizializzazione degli attributi propri e chiamando il costruttore della classe genitore.

4.  **Classe JeegRobot:**
    * Creare una classe `JeegRobot` che utilizzi la object composition per definire un robot Jeeg.
    * La classe `JeegRobot` deve avere quattro attributi: `ubDx` (UpperBody), `ubSX` (UpperBody), `lbDx` (LowerBody), e `lbSx` (LowerBody) per rappresentare rispettivamente la parte superiore destra, superiore sinistra, inferiore destra e inferiore sinistra del robot.
    * Definire il costruttore della classe `JeegRobot` che accetti come parametri due oggetti `UpperBody` e due oggetti `LowerBody`.
    * Implementare nella classe JeegRobot un metodo `attackLeft()` che esegue un'azione di attacco utilizzando l'oggetto associato alla parte superiore sinistra (ubSX) del robot.

5.  **Classe App (Main):**
    * Creare una classe `App` con il metodo `main()` per testare il sistema.
    * Nel metodo `main()`:
        * Creare istanze degli oggetti `Engine`, `Wing`.
        * Creare un oggetto `JeegRobot`, passando le istanze di `Engine` e `Wing` al costruttore per assemblare il robot (es. due ali come parte superiore e due motori come parte inferiore).
        * Eseguire delle azioni sul robot Jeeg utilizzando i metodi definiti (es. `attackLeft()`).
        * Dimostrare l'utilizzo del casting esplicito per chiamare un metodo specifico di una sottoclasse (es. `forward()` della classe `Wing`) su un oggetto dichiarato come tipo della superclasse (`UpperBody`).