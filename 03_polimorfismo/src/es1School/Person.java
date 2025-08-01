package es1School;

public abstract class Person {
    // attributi
    String name;
    String surname;
    int id;

    // costruttore
    public Person(String name, String surname, int id) {
        this.name = name;
        this.surname = surname;
        this.id = id;
    }

    // metodo astratto
    public abstract void getInfo();

}
