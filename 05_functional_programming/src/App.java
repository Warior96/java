import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        List<Apple> apples = new ArrayList<>();

        apples.add(new Apple(Color.RED, 100.5));
        apples.add(new Apple(Color.RED, 200.0));
        apples.add(new Apple(Color.GREEN, 192.0));
        apples.add(new Apple(Color.YELLOW, 187.8));
        apples.add(new Apple(Color.YELLOW, 120.0));

        // 1 solo mele rosse
        System.out.println("funzione specifica su mele rosse");
        redApples(apples);

        // 1.5 mele con specifico colore
        System.out.println("\nfunzione su mele indicando colore");
        colorApples(apples, Color.RED);

        // 2 mele con peso superiore a 150
        System.out.println("\nfunzione specifica su mele con peso superiore a 150");
        moreWheightApples(apples);

        // 2.5 mele con peso superiore a parametro
        System.out.println("\nfunzione su mele con peso superiore a parametro");
        heavierApples(apples, 150);

        // 3 colore e peso
        System.out.println("\nfunzione su mele con peso superiore a parametro e colore");
        filteredApples(apples, Color.YELLOW, 150);

        // 4 functional programming
        // funzioni con lambda
        System.out.println("\nfunctional programming");
        Predicate<Apple> isRed = (Apple apple) -> apple.getColor() == Color.RED;
        Predicate<Apple> isGreen = (Apple apple) -> apple.getColor() == Color.GREEN;
        Predicate<Apple> isYellow = (Apple apple) -> apple.getColor().equals(Color.YELLOW);
        Predicate<Apple> isHeavy = (Apple apple) -> apple.getWeight() > 150;
        Predicate<Apple> isLight = (Apple apple) -> apple.getWeight() < 150;

        functionalApples(apples, isRed);
        functionalApples(apples, isGreen);
        functionalApples(apples, isYellow);
        functionalApples(apples, isHeavy);
        functionalApples(apples, isLight);

        Predicate<Apple> isRedAndHeavy = isRed.and(isHeavy);
        Predicate<Apple> isRedOrYellow = isRed.or(isYellow);

        System.out.println("\nrosse pesanti");
        List<Apple> rossePesanti = apples.stream().filter(isRedAndHeavy).toList();
        System.out.println(rossePesanti);

        System.out.println("\nrosse o gialle");
        List<Apple> rosseOgialle = apples.stream().filter(isRedOrYellow).toList();
        System.out.println(rosseOgialle);

        System.out.println("\nrosse e doppio peso");
        List<Apple> rosseDoppioPeso = apples.stream()
                .filter(isRed)
                .map(apple -> new Apple(apple.getColor(), apple.getWeight() * 2))
                .toList();
        System.out.println(rosseDoppioPeso);

    }

    // 1 solo mele rosse
    public static void redApples(List<Apple> apples) {

        List<Apple> redApples = new ArrayList<>();
        for (Apple apple : apples) {
            if (apple.getColor() == Color.RED) {
                redApples.add(apple);
                // stampa singola mela rossa
                System.out.println(apple);
            }
        }
        // stampa tutte le mele rosse
        System.out.println(redApples);
    }

    // 1.5 mele con colore specifico
    public static void colorApples(List<Apple> apples, Color color) {
        List<Apple> colorApples = new ArrayList<>();
        for (Apple apple : apples) {
            if (apple.getColor() == color) {
                colorApples.add(apple);
                // stampa singola mela
                System.out.println(apple);
            }
        }
        // stampa tutte le mele
        System.out.println(colorApples);
    }

    // 2 mele con peso superiore a 150
    public static void moreWheightApples(List<Apple> apples) {
        List<Apple> moreWheightApple = new ArrayList<>();
        for (Apple apple : apples) {
            if (apple.getWeight() > 150) {
                moreWheightApple.add(apple);
                // stampa singola mela più pesante di 150
                System.out.println(apple);
            }
        }
        // stampa tutte mele più pesante di 150
        System.out.println(moreWheightApple);
    }

    // 2.5 mele con peso superiore a parametro
    public static void heavierApples(List<Apple> apples, double weight) {
        List<Apple> heavierApple = new ArrayList<>();
        for (Apple apple : apples) {
            if (apple.getWeight() > weight) {
                heavierApple.add(apple);
                // stampa singola mela più pesante di parametro
                System.out.println(apple);
            }
        }
        // stampa tutte mele più pesante di parametro
        System.out.println(heavierApple);
    }

    // 3 colore e peso
    public static void filteredApples(List<Apple> apples, Color color, double weight) {
        List<Apple> filteredApples = new ArrayList<>();
        for (Apple apple : apples) {
            if (apple.getColor() == color && apple.getWeight() > weight) {
                filteredApples.add(apple);
                // stampa singola mela
                System.out.println(apple);
            }
        }
        // stampa tutte le mele
        System.out.println(filteredApples);
    }

    // functional programming
    public static List<Apple> functionalApples(List<Apple> apples, Predicate<Apple> predicate) {
        List<Apple> functionalApple = new ArrayList<>();
        for (Apple apple : apples) {
            if (predicate.test(apple)) {
                functionalApple.add(apple);
                // stampa singola mela
                System.out.println(apple);
            }
        }
        // stampa tutte le mele
        // System.out.println(functionalApple);
        return functionalApple;
    }

}
