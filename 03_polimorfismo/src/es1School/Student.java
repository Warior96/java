package es1School;

public class Student extends Person {

    // attributi di student
    public String course;
    public String[] subjects;
    public int gradesAvg;
    public boolean taxesPaid;

    // costruttore
    public Student(String name, String surname, int id, String course, String[] subjects, int gradesAvg,
            boolean taxesPaid) {
        // costruttore della superclasse Person
        super(name, surname, id);
        // costruttore di student
        this.course = course;
        this.subjects = subjects;
        this.gradesAvg = gradesAvg;
        this.taxesPaid = taxesPaid;
    }

    // metodo astratto getInfo della superclasse Person con override
    @Override
    public void getInfo() {
        System.out.println();
        System.out.println("Dati dello studente");
        System.out.println("Nome: " + name);
        System.out.println("Cognome: " + surname);
        System.out.println("Matricola: " + id);
        System.out.println("Iscritto al corso: " + course);
        System.out.println("Materie del corso: ");
        for (String subject : subjects) {
            System.out.println("- " + subject);
        }
        System.out.println("Media voti: " + gradesAvg);
        System.out.println("Tasse pagate: " + taxesPaid);
    }

}
