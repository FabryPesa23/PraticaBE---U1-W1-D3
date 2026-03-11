package Exercise1;
import Exercise1.entities.Rettangolo;

public class Main {
    public static void main(String[] args) {
        Rettangolo rett1 = new Rettangolo(5, 10);
        Rettangolo rett2 = new Rettangolo(3, 7);

        System.out.println("--- Rettangolo ---");
        Rettangolo.stampaRettangolo(rett1);

        System.out.println("\n--- Doppio Rettangolo ---");
        Rettangolo.stampaDueRettangoli(rett1, rett2);
    }
}