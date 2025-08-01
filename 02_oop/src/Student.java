public class Student extends User {
    public String matricola;
    public String course;

    public Student(String name, String surname, int age, String email, String password, String matricola,
            String course) {
        super(name, surname, age, email, password);
        this.matricola = matricola;
        this.course = course;
    }

    public void introduceYourself() {
        super.introduceYourself();
        System.out.println("Sono uno studente di " + course + " con matricola " + matricola + ".");
    }

    public boolean isMyTeacher(Teacher teacher) {
        return this.course.equals(teacher.subject);
    }

}
