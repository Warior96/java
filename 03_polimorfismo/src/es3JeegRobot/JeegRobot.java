package es3JeegRobot;

import es3JeegRobot.abstrac_class.LowerBody;
import es3JeegRobot.abstrac_class.UpperBody;

public class JeegRobot {

    // * La classe `JeegRobot` deve avere quattro attributi: `ubDx` (UpperBody),
    // `ubSX` (UpperBody), `lbDx` (LowerBody), e `lbSx` (LowerBody) per
    // rappresentare rispettivamente la parte superiore destra, superiore sinistra,
    // inferiore destra e inferiore sinistra del robot.
    // * Definire il costruttore della classe `JeegRobot` che accetti come parametri
    // due oggetti `UpperBody` e due oggetti `LowerBody`.
    // * Implementare nella classe JeegRobot un metodo `attackLeft()` che esegue
    // un'azione di attacco utilizzando l'oggetto associato alla parte superiore
    // sinistra (ubSX) del robot.

    public UpperBody ubDx;
    public UpperBody ubSX;
    public LowerBody lbDx;
    public LowerBody lbSx;

    public JeegRobot(UpperBody ubDx, UpperBody ubSX, LowerBody lbDx, LowerBody lbSx) {
        this.ubDx = ubDx;
        this.ubSX = ubSX;
        this.lbDx = lbDx;
        this.lbSx = lbSx;
    }

    public void attackLeft() {
        ubSX.upper_attack();
    }

    public void attackRight() {
        ubDx.upper_attack();
    }

    public void useLowerBodyRight() {
        lbDx.low_attack();
    }

    public void useLowerBodyLeft() {
        lbSx.low_attack();
    }

}
