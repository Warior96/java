public class EsercizioDue {
    public static void main(String[] args) {
        System.out.println(" ");

        int[] numeri = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

        // media di tutti i numeri
        float somma = 0;
        for (int i = 0; i < numeri.length; i++) {
            somma += numeri[i];
        }
        float media = somma / numeri.length;
        System.out.println("La media dei numeri è " + media);

        // media numeri pari e diasari
        float sommaPari = 0;
        int counterPari = 0;
        float sommaDispari = 0;
        int counterDispari = 0;
        for (int i = 0; i < numeri.length; i++) {
            if (numeri[i] % 2 == 0) {
                sommaPari += numeri[i];
                counterPari++;
            } else {
                sommaDispari += numeri[i];
                counterDispari++;
            }
        }
        float mediaPari = sommaPari / counterPari;
        System.out.println("La media dei numeri pari e' " + mediaPari);
        float mediaDispari = sommaDispari / counterDispari;
        System.out.println("La media dei numeri dispari e' " + mediaDispari);

    }
}
