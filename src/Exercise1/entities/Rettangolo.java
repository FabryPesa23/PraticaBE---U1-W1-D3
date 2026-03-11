package Exercise1.entities;

public class Rettangolo {
    // ATTRIBUTI
    private double height;
    private double width;

    // COSTRUTTORI
    public Rettangolo(double height, double width) {
        this.height = height;
        this.width = width;
    }
    // METODI
    public double getPerimetro() {
        return (this.height + this.width) * 2;
    }

    public double getArea() {
        return this.height * this.width;
    }

    public static void stampaRettangolo(Rettangolo r) {
        System.out.println("Area: " + r.getArea());
        System.out.println("Perimetro: " + r.getPerimetro());
    }

    public static void stampaDueRettangoli(Rettangolo r1, Rettangolo r2) {
        System.out.println("Primo Rettangolo:");
        stampaRettangolo(r1);

        System.out.println("Secondo Rettangolo:");
        stampaRettangolo(r2);

        double sommaAree = r1.getArea() + r2.getArea();
        double sommaPerimetri = r1.getPerimetro() + r2.getPerimetro();

        System.out.println("Somma Aree: " + sommaAree);
        System.out.println("Somma Perimetri: " + sommaPerimetri);
    }



}
