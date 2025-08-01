import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Esercizio OOP1");

        // primo utente
        User user1 = new User("Utente", "Uno", 28, "utente@uno.it", "123456");
        user1.introduceYourself();

        // secondo utente
        User user2 = new User("Utente", "Due", 35, "utente@due.it", "123456");
        user2.introduceYourself();

        // primo docente
        Teacher teacher1 = new Teacher("Fabrizio", "Bianchi", 35, "fabrizio@bianchi.it", "123456", "HTML", 2.4);
        teacher1.introduceYourself();

        // primo studente
        Student student1 = new Student("Andrea", "Pane", 28, "andrea@pane.it", "123456", "555555", "HTML");
        student1.introduceYourself();

        if (teacher1.isMyStudent(student1)) {
            System.out.println("Il docente " + teacher1.name + " è l'insegnante di " + student1.name + ".");
        } else {
            System.out.println("Il docente " + teacher1.name + " non è l'insegnante di " + student1.name + ".");
        }

        System.out.println(user1.equals(user2));

        Scanner scanner = new Scanner(System.in);
        System.out.print("Inserisci password per login: ");
        String password = scanner.nextLine();
        boolean login = student1.login(password);

        if (login) {
            System.out.println("Inserisci la password per modificare i dati: ");
            String password1 = scanner.nextLine();
            student1.changeData("Antonio", "Forgetta", 30, "antonio@forgetta.it", password1);
        } else {
            System.out.println("Password errata.");
        }

        if (login) {
            System.out.print("Inserisci l'attuale password per modificarla: ");
            String password2 = scanner.nextLine();
            boolean checkPassword = student1.checkPassword(password2);
            if (checkPassword) {
                System.out.println("Inserisci la nuova password: ");
                String newPassword = scanner.nextLine();
                student1.setPassword(newPassword);
                System.out.println("Password cambiata. Adesso è: " + student1.getPassword());
            }
        } else {
            System.out.println("Password errata.");
        }
        scanner.close();

        student1.introduceYourself();
    }
}
