package Exercise2.entities;

public class SIM {
    // ATTRIBUTI
    private String numeroTelefono;
    private double credito;
    private Chiamata[] ultimeChiamate;

    // COSTRUTTORI
    public SIM(String numeroTelefono, double credito, Chiamata[] chiamatePrecedenti) {
        // COSTRUTTORI
        this.numeroTelefono = numeroTelefono;
        this.credito = credito;
        this.ultimeChiamate = chiamatePrecedenti;
    }
    public void stampaDatiSIM() {
        System.out.println("SIM Numero: " + this.numeroTelefono);
        System.out.println("Credito residuo: " + this.credito + "€");
        System.out.println("Ultime 5 chiamate:");

        for (int i = 0; i < ultimeChiamate.length; i++) {
            if (ultimeChiamate[i] == null) {
                System.out.println((i + 1) + ": Nessuna chiamata registrata");
            } else {
                System.out.println((i + 1) + ": " + ultimeChiamate[i].getNumeroChiamato() +
                        " (" + ultimeChiamate[i].getDurata() + " min)");
            }
        }
    }
}