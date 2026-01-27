package spis.domena.raporty;
import spis.domena.raporty.RaportUI;

public class PolecenieDrukuj implements Polecenie {

    private final RaportUI raport;

    public PolecenieDrukuj(RaportUI raport) {
        this.raport = raport;
    }

    @Override
    public void wykonaj() {
        System.out.println("=== DRUK RAPORTU ===");
        System.out.println(raport.zwrocZawartosc());
        System.out.println("====================");
    }
}
