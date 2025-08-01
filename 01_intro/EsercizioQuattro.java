public class EsercizioQuattro {
    public static void main(String[] args) {
        System.out.println(" ");

        int[] numeri = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

        int max = numeri[0];
        for (int i = 1; i < numeri.length; i++) {
            if (numeri[i] > max) {
                max = numeri[i];
            }
        }
        System.out.println("L'elemento maggiore dell'array è " + max);
    }
}
