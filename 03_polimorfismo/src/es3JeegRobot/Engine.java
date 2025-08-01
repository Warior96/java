package es3JeegRobot;

import es3JeegRobot.abstrac_class.LowerBody;

public class Engine extends LowerBody {

    // * `Engine`: estende `LowerBody` e implementa il metodo `low_attack()`.

    public Engine(String lower_body_side) {
        super(lower_body_side);
    }

    @Override
    public void low_attack() {
        System.out.println("Massima potenza ai motori");
    }

}
