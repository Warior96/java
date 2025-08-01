package es3JeegRobot;

import es3JeegRobot.abstrac_class.LowerBody;
import es3JeegRobot.interface_files.Move;

public class Leg extends LowerBody implements Move {

    // * `Leg`: estende `LowerBody`, implementa l'interfaccia `Move` e ha un
    // attributo `material` (String). Implementa tutti i metodi di `Move` e
    // `low_attack()`.

    String material;

    public Leg(String lower_body_side, String material) {
        super(lower_body_side);
        this.material = material;
    }

    @Override
    public void forward() {
        System.out.println("Andiamo avanti");
    }

    @Override
    public void back() {
        System.out.println("Ritorniamo indietro");
    }

    @Override
    public void left() {
        System.out.println("Passo a sinistra");
    }

    @Override
    public void right() {
        System.out.println("Passo a destra");
    }

    @Override
    public void jump() {
        System.out.println("Salto con " + lower_body_side);
    }

    @Override
    public void run() {
        System.out.println("Corro con " + lower_body_side);
    }

    @Override
    public void low_attack() {
        System.out.println("Attacco basso come in Double Dragon");
    }

}
