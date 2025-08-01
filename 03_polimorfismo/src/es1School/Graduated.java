package es1School;

public class Graduated extends Student {
    // attributi di graduated
    public boolean isGraduated;
    public int yearsOfGraduation;

    // costruttore
    public Graduated(String name, String surname, int id, String course, String[] subjects, int gradesAvg,
            boolean taxesPaid, boolean isGraduated, int yearsOfGraduation) {
        // costruttore della superclasse Student e Person
        super(name, surname, id, course, subjects, gradesAvg, taxesPaid);
        // costruttore di graduated
        this.isGraduated = isGraduated;
        this.yearsOfGraduation = yearsOfGraduation;
    }

    // metodo
    public void getInfoGraduation() {
        System.out.println("Laureato: " + isGraduated);
        System.out.println("Anno della laurea: " + yearsOfGraduation);
        System.out.println();
    }

}
