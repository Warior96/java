package es3JeegRobot.abstrac_class;

public abstract class LowerBody {

    // * La classe `LowerBody` deve avere un attributo `lower_body_side` (String) e
    // un metodo astratto `low_attack()`.

    public String lower_body_side;

    public LowerBody(String lower_body_side) {
        this.lower_body_side = lower_body_side;
    }

    public abstract void low_attack();

}
