package es2Ristorante;

public class Restaurant {

    // attributi
    private String name;
    private Dish[] dishes;
    private Drink[] drinks;

    // costruttore
    public Restaurant(String name, Dish[] dishes, Drink[] drinks) {
        this.name = name;
        this.dishes = dishes;
        this.drinks = drinks;
    }

    // metodo stampamenu
    public void stampamenu() {
        System.out.println("-- MENU di " + name + " --");
        System.out.println("Menu food prevede: ");
        for (Dish dish : dishes) {
            System.out.println("- " + dish.getName() + " -> " + dish.getPrice());
        }
        System.out.println("Menu drink di prevede: ");
        for (Drink drink : drinks) {
            System.out.println("- " + drink.getName() + " -> " + drink.getPrice());
        }
    }

    // metodo stampaingredienti
    public void stampaingredienti(String piattoRichiesto) {
        piattoRichiesto = piattoRichiesto.toLowerCase();
        boolean isFinded = false;
        for (Dish piatto : dishes) {
            if (piatto.getName().toLowerCase().equals(piattoRichiesto)) {
                System.out.println("-- INGREDIENTI DI " + piatto.getName() + " --");
                for (String ingrediente : piatto.getIngredients()) {
                    System.out.println("- " + ingrediente);
                }
                isFinded = true;
                break;
            }
        }
        if (!isFinded) {
            System.out.println("Piatto non trovato");
        }
    }

    // metodi getter
    public String getName() {
        return name;
    }

    public Dish[] getDishes() {
        return dishes;
    }

    public Drink[] getDrinks() {
        return drinks;
    }

}
