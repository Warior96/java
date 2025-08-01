package es2Ristorante;

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println(" ");

        // array di oggetti di classe dish
        Dish[] dishes = {
                new Dish("Lasagna", 12.50,
                        new String[] { "pasta fresca lasagne", "ragu", "mozzarella", "parmigiano", "besciamella" }),
                new Dish("Cannelloni", 10.50,
                        new String[] { "pasta fresca cannelloni", "carne macinata", "sugo di pomodoro", "mozzarella" }),
                new Dish("PatateRisoeCozz", 14, new String[] { "patate", "riso", "cozze", "sugo di pomodoro" })
        };

        // array di oggetti di classe drink
        Drink[] drinks = {
                new Drink("Mojito", 6),
                new Drink("Jin Lemon", 7),
                new Drink("Daiquiri", 8.50)
        };

        // oggetto di classe restaurant
        Restaurant daRomeo = new Restaurant("Da Romeo", dishes, drinks);
        // metodo stampamenu di classe restaurant
        daRomeo.stampamenu();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Inserisci il nome del piatto: ");
        String piatto = scanner.nextLine();
        scanner.close();
        // metodo stampaingredienti di classe restaurant
        daRomeo.stampaingredienti(piatto);
    }
}
