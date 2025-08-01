public class User {
    public String name;
    public String surname;
    public int age;
    public String email;
    private String password;

    // costruttore
    public User(String name, String surname, int age, String email, String password) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.email = email;
        this.password = password;
    }

    // metodo presentazione
    public void introduceYourself() {
        System.out.println("Salve, il mio nome è " + name + " " + surname + ", ho " + age + " anni.");
    }

    // metodo login
    // public boolean login(String password) {
    // if (this.password.equals(password)) {
    // System.out.println("Login effettuato.");
    // return true;
    // } else {
    // System.out.println("Password errata.");
    // return false;
    // }
    // }

    // controllo password
    public boolean checkPassword(String password) {
        if (this.getPassword().equals(password)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean login(String password) {
        if (this.checkPassword(password)) {
            System.out.println("Login effettuato.");
            return true;
        } else {
            System.out.println("Password errata.");
            return false;
        }
    }

    // modifica dati
    public void changeData(String name, String surname, int age, String email, String password) {
        if (this.checkPassword(password)) {
            this.name = name;
            this.surname = surname;
            this.age = age;
            this.email = email;
        } else {
            System.out.println("Password errata.");
        }
    }

    // getter
    public String getPassword() {
        return password;
    }

    // setter
    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public boolean equals(Object obj) { // return as soon as possible
        // confronto su riferimenti
        if (this == obj)
            return true;
        // controllo se obj è null o se le classi sono diverse
        if (obj == null || this.getClass() != obj.getClass())
            return false;
        // confronto tra fields con casting di obj in NameClass
        User user = (User) obj; // casting
        if (this.name == user.name && this.surname == user.surname && this.age == user.age && this.email == user.email)
            return true;
        // ritorno di default
        return false;
    }

}
