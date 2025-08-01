package it.aulab.models;

public class Leg {

    public void walkForward() {
        System.out.println("Vado avanti");
    }

    public void walkBackward() {
        System.out.println("Vado indietro");
    }

    @Override
    public String toString() {
        return "Gambe";
    }

}
