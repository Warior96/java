package es1School;

public class Teacher extends Person {

    // attributi di teacher
    public String subject;
    public int teachingHours;
    public boolean isPermanent;

    // costruttore
    public Teacher(String name, String surname, int id, String subject, int teachingHours, boolean isPermanent) {
        // costruttore della superclasse Person
        super(name, surname, id);
        // costruttore di teacher
        this.subject = subject;
        this.teachingHours = teachingHours;
        this.isPermanent = isPermanent;
    }

    // metodo astratto getInfo della superclasse Person con override
    @Override
    public void getInfo() {
        System.out.println();
        System.out.println("Dati del docente");
        System.out.println("Nome: " + name);
        System.out.println("Cognome: " + surname);
        System.out.println("Matricola: " + id);
        System.out.println("Corso: " + subject);
        System.out.println("Media voti: " + teachingHours);
        System.out.println("Docente di ruolo: " + isPermanent);
    }

}
