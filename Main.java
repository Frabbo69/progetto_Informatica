public class Main {
    public static void main(String[] args) {
        Ville villa1 = new Ville("Via Roma 1", "Milano", 5, 250.0, 2, 150.0, true);
        Ville villa2 = new Ville("Via Milano 10", "Roma", 5, 250.0, 2, 150.0, true);
        Appartamento appartamento1 = new Appartamento("Via Torino 5", "Napoli", 3, 80.0, 4, true, 1);
        Appartamento appartamento2 = new Appartamento("Via Napoli 20", "Firenze", 3, 80.0, 4, true, 1);

        System.out.println("Dettagli Villa 1:");
        System.out.println(villa1.mostraVille());
        System.out.println("Dettagli Villa 2:");
        System.out.println(villa2.mostraVille());
        System.out.println(villa1.ugualeavilla(villa2));

        System.out.println("\nDettagli Appartamento 1:");
        System.out.println(appartamento1.mostraAppartamento());
        System.out.println("Dettagli Appartamento 2:");
        System.out.println(appartamento2.mostraAppartamento());
        System.out.println(appartamento1.ugualeAppartamento(appartamento2));
    }
}
