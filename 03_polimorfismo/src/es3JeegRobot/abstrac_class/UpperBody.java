package es3JeegRobot.abstrac_class;

public abstract class UpperBody {

    // * La classe `UpperBody` deve avere un attributo `upper_body_side` (String) e
    // due metodi astratti `upper_attack()` e `defence()`.

    public String upper_body_side;

    public UpperBody(String upper_body_side) {
        this.upper_body_side = upper_body_side;
    }

    public abstract void upper_attack();

    public abstract void defence();

}
