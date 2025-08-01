import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class App {
    static final String connection_string = "jdbc:mysql://localhost:3306/jdbc?user=root&password=root";

    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection = DriverManager.getConnection(connection_string);
        // obj che converte string SQL in interrogazione a database
        Statement statement = connection.createStatement();
        // inserire comando SQL anche con Join
        ResultSet resultSet = statement.executeQuery("SELECT * FROM users");
        while (resultSet.next()) {
            System.out.println("name: " + resultSet.getString("name"));
            System.out.println("age: " + resultSet.getLong("age"));
        }
        System.out.println("utenti con nome Giuseppe");
        ResultSet resultSetGiuseppe = statement.executeQuery("SELECT * FROM users WHERE name = 'Giuseppe'");
        while (resultSetGiuseppe.next()) {
            System.out.println("name: " + resultSetGiuseppe.getString("name"));
            System.out.println("age: " + resultSetGiuseppe.getLong("age"));
        }
        System.out.println("utenti join");
        ResultSet resultSetJoin = statement
                .executeQuery("SELECT * FROM users JOIN restaurants ON users.id = restaurants.user_id");
        while (resultSetJoin.next()) {
            System.out.println("name: " + resultSetJoin.getString("name"));
            System.out.println("age: " + resultSetJoin.getLong("age"));
        }
        System.out.println("utenti con rist tra 20 e 26");
        ResultSet resultSetJoin1 = statement.executeQuery(
                "SELECT * FROM users JOIN restaurants ON users.id = restaurants.user_id WHERE age BETWEEN 20 AND 26");
        while (resultSetJoin1.next()) {
            System.out.println("name: " + resultSetJoin1.getString("name"));
            System.out.println("age: " + resultSetJoin1.getLong("age"));
        }

    }
}
