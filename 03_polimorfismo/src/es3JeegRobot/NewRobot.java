package es3JeegRobot;

import es3JeegRobot.abstrac_class.LowerBody;
import es3JeegRobot.abstrac_class.UpperBody;

public class NewRobot {

    public static void main(String[] args) {

        // * Creare istanze degli oggetti `Engine`, `Wing`.
        // * Creare un oggetto `JeegRobot`, passando le istanze di `Engine` e `Wing` al
        // costruttore per assemblare il robot (es. due ali come parte superiore e due
        // motori come parte inferiore).
        // * Eseguire delle azioni sul robot Jeeg utilizzando i metodi definiti (es.
        // `attackLeft()`).
        // * Dimostrare l'utilizzo del casting esplicito per chiamare un metodo
        // specifico di una sottoclasse (es. `forward()` della classe `Wing`) su un
        // oggetto dichiarato come tipo della superclasse (`UpperBody`).

        System.out.println("Creazione del robot defiitivo");
        LowerBody lowerBody1 = new Engine("left engine");
        LowerBody lowerBody2 = new Engine("right engine");
        UpperBody upperBody1 = new Wing("left wing");
        UpperBody upperBody2 = new Wing("right wing");
        JeegRobot robot1 = new JeegRobot(upperBody1, upperBody2, lowerBody1, lowerBody2);
        robot1.useLowerBodyLeft();
        ((Wing) robot1.ubDx).forward();
        robot1.attackLeft();
        robot1.useLowerBodyRight();

    }

}
