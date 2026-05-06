public class Appartamento extends Abitazione {
    protected int n_piano;
    protected boolean ascensore;
    protected int n_terrazzino;

    public Appartamento(String indirizzo, String citta, int numeroStanze, double superficie,
            int n_piano, boolean ascensore, int n_terrazzino) {
        super(indirizzo, citta, numeroStanze, superficie);
        this.n_piano = n_piano;
        this.ascensore = ascensore;
        this.n_terrazzino = n_terrazzino;
    }

    public String mostraAppartamento() {
        return String.format("%s, Numero Piano: %d, Ascensore: %b, Numero Terrazzino: %d",
                mostrabit(), n_piano, ascensore, n_terrazzino);
    }

    public boolean ugualeAppartamento(Appartamento altra) {
        return super.ugualea(altra) // confronta stanze + superficie
                && this.n_piano == altra.n_piano
                && this.ascensore == altra.ascensore
                && this.n_terrazzino == altra.n_terrazzino;
    }
}
