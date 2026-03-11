package Exercise2.entities;

public class Chiamata {
    // ATTRIBUTI
    private double durata;
    private String numeroChiamato;

    // COSTRUTTORI
    public Chiamata(double durata, String numeroChiamato) {
        this.durata = durata;
        this.numeroChiamato = numeroChiamato;
    }

    // METODI
    public double getDurata() { return durata; }
    public String getNumeroChiamato() { return numeroChiamato; }
}