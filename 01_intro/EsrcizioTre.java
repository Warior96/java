public class EsrcizioTre {
    public static void main(String[] args) {
        System.out.println(" ");

        int[] numeri = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        System.out.print("I numeri pari dell'array sono: ");

        for (int i = 0; i < numeri.length; i++) {
            if (i % 2 != 0) {
                System.out.print(numeri[i] + " ");
            }
        }
    }
}
