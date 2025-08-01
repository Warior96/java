package es3JeegRobot;

import es3JeegRobot.abstrac_class.UpperBody;
import es3JeegRobot.interface_files.Move;

public class Wing extends UpperBody implements Move {

    // * `Wing`: estende `UpperBody` e implementa l'interfaccia `Move`. Implementa
    // tutti i metodi di `Move`, `upper_attack()` e `defence()`

    public Wing(String upper_body_side) {
        super(upper_body_side);
    }

    @Override
    public void forward() {
        System.out.println("In picchiata");
    }

    @Override
    public void back() {
        System.out.println("Cabrata");
    }

    @Override
    public void left() {
        System.out.println("Virare a sinistra");
    }

    @Override
    public void right() {
        System.out.println("Virare a destra");
    }

    @Override
    public void jump() {
        System.out.println("Decollo");
    }

    @Override
    public void run() {
        System.out.println("Massima velocità");
    }

    @Override
    public void upper_attack() {
        System.out.println("Fuoco con la mitragliatrice");
    }

    @Override
    public void defence() {
        System.out.println("Manovra evasiva");
    }

}
