package Exercise2;

import Exercise2.entities.SIM;
import Exercise2.entities.Chiamata;

public class Main {
    public static void main(String[] args) {

        Chiamata[] listaChiamate = new Chiamata[5];
        listaChiamate[0] = new Chiamata(5.52, "333445566");
        listaChiamate[1] = new Chiamata(10.21, "347312239");
        listaChiamate[2] = new Chiamata(8.44, "327112883");
        listaChiamate[3] = new Chiamata(7.11, "337142231");
        listaChiamate[4] = new Chiamata(3.19, "347112734");

        SIM miaSim = new SIM("333-1234567", 15.5, listaChiamate);

        System.out.println("--- Dati SIM con Chiamate ---");
        miaSim.stampaDatiSIM();
    }
}