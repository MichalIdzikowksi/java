package spis.domena.raporty;

import spis.domena.raporty.Polecenie;

public class PrzyciskMenu {

    private Polecenie polecenie;

    public PrzyciskMenu(Polecenie polecenie) {
        this.polecenie = polecenie;
    }

    public void ustawPolecenie(Polecenie polecenie) {
        this.polecenie = polecenie;
    }

    public void kliknij() {
        if (polecenie == null) throw new IllegalStateException("Brak polecenia dla przycisku menu");
        polecenie.wykonaj();
    }
}
