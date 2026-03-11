package Exercise2.entities;

public class SIM {
    private String numeroTelefono;
    private double credito;
    private Chiamata[] ultimeChiamate;

    // Costruttore
    public SIM(String numeroTelefono, double credito, Chiamata[] chiamatePrecedenti) {
        this.numeroTelefono = numeroTelefono;
        this.credito = credito;
        this.ultimeChiamate = chiamatePrecedenti;
    } // <--- Questa chiude il COSTRUTTORE

    // Metodo di stampa (DEVE stare dentro la classe SIM)
    public void stampaDatiSIM() {
        System.out.println("SIM Numero: " + this.numeroTelefono);
        System.out.println("Credito residuo: " + this.credito + "€");
        System.out.println("Ultime 5 chiamate:");

        for (int i = 0; i < ultimeChiamate.length; i++) {
            if (ultimeChiamate[i] == null) {
                System.out.println((i + 1) + ": Nessuna chiamata registrata");
            } else {
                // Assicurati che in Chiamata.java ci siano i metodi getNumeroChiamato() e getDurata()
                System.out.println((i + 1) + ": " + ultimeChiamate[i].getNumeroChiamato() +
                        " (" + ultimeChiamate[i].getDurata() + " min)");
            }
        }
    }
}