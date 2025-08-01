public class Teacher extends User {
    public String subject;
    public double experience;

    public Teacher(String name, String surname, int age, String email, String password, String subject,
            double experience) {
        super(name, surname, age, email, password);
        this.subject = subject;
        this.experience = experience;
    }

    public void introduceYourself() {
        super.introduceYourself();
        System.out.println("Sono un insegnante di " + subject + " con esperienza di " + experience + " anni.");
    }

    public boolean isMyStudent(Student student) {
        return this.subject.equals(student.course);
    }

}
