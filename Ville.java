public class Ville extends Abitazione {
    protected int numeroPiani;
    protected double superGiardino;
    protected boolean piscina;

    public Ville(String indirizzo, String citta, int numeroStanze, double superficie,
            int numeroPiani, double superGiardino, boolean piscina) {
        super(indirizzo, citta, numeroStanze, superficie);
        this.numeroPiani = numeroPiani;
        this.superGiardino = superGiardino;
        this.piscina = piscina;
    }

    public String mostraVille() {
        return String.format("%s\n Numero Piani: %d\n Superficie Giardino: %.2f mq\n Piscina: %b", mostrabit(),
                numeroPiani, superGiardino, piscina);
    }

    public boolean ugualeavilla(Ville altra) {
       return   super.ugualea(altra) // confronta stanze + superficie
                && this.numeroPiani == altra.numeroPiani
                && this.superGiardino == altra.superGiardino
                && this.piscina == altra.piscina;
      
    }
}
