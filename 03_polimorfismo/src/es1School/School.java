package es1School;

public class School {
    public static void main(String[] args) {

        String[] hydraulicSubjects = { "Meccanica dei fluidi", "Idrodinamica", "Idrostatica" };
        // oggetto student figlio di person
        Student luigi = new Student("Luigi", "Verdi", 234, "Idraulica", hydraulicSubjects, 7, false);
        // metodo astratto getInfo della superclasse Person sovrascritto in Student
        luigi.getInfo();

        // oggetto teacher figlio di person
        Teacher roberto = new Teacher("Roberto", "Russo", 666, "Java", 20, true);
        // metodo astratto getInfo della superclasse Person sovrascritto in Teacher
        roberto.getInfo();

        String[] techSubjects = { "Html", "Css", "Js", "PHP", "Java" };
        // oggetto graduated figlio di student a sua volta figlio di person
        Graduated giovanni = new Graduated("Giovanni", "Storti", 541, "Informatica", techSubjects, 0, true, true, 2000);
        // metodo astratto getInfo della superclasse Person sovrascritto in Student
        giovanni.getInfo();
        // metodo getInfoGraduation di Graduated
        giovanni.getInfoGraduation();
    }
}
