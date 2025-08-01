package it.aulab.models;

public class Jeeg {

    private Arm armLeft;
    private Arm armRight;
    private Leg legs;

    public Jeeg(Arm armLeft, Arm armRight, Leg legs) {
        this.armLeft = armLeft;
        this.armRight = armRight;
        this.legs = legs;
    }

    public Arm getArmLeft() {
        return armLeft;
    }

    public void setArmLeft(Arm armLeft) {
        this.armLeft = armLeft;
    }

    public Arm getArmRight() {
        return armRight;
    }

    public void setArmRight(Arm armRight) {
        this.armRight = armRight;
    }

    public Leg getLegs() {
        return legs;
    }

    public void setLegs(Leg legs) {
        this.legs = legs;
    }

}
