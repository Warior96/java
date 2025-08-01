package es2Ristorante;

public class Drink {

    // attributi
    private String name;
    private double price;

    // costruttore
    public Drink(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // metodi getter e setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
