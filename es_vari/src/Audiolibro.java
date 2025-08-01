public class Audiolibro extends Libro {
    // b
    private int durataMinuti;

    public Audiolibro(String titolo, String autore, int numeroPagine, int durataMinuti) {
        super(titolo, autore, numeroPagine);
        this.durataMinuti = durataMinuti;
    }

}
