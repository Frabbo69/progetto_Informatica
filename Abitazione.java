public class Abitazione {

    protected String indirizzo;
    protected String citta;
    protected int numeroStanze;
    protected double superficie;

    public Abitazione(String indirizzo, String citta, int numeroStanze, double superficie) {
        this.indirizzo = indirizzo;
        this.citta = citta;
        this.numeroStanze = numeroStanze;
        this.superficie = superficie;
    }

    public void setCitta(String citta) {
        this.citta = citta;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    public void setNumeroStanze(int numeroStanze) {
        this.numeroStanze = numeroStanze;
    }

    public void setSuperficie(double superficie) {
        this.superficie = superficie;
    }

    public String getCitta() {
        return citta;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    public int getNumeroStanze() {
        return numeroStanze;
    }

    public double getSuperficie() {
        return superficie;
    }

    public String mostrabit() {
        return String.format("Indirizzo: %s\n Città: %s, Numero Stanze: %d\n Superficie: %.2f mq",
                indirizzo, citta, numeroStanze, superficie);
    }

    public boolean ugualea(Abitazione altra) {
        return this.numeroStanze == altra.numeroStanze && this.superficie == altra.superficie;

    }
}