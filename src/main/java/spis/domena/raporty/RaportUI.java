package spis.domena.raporty;

import spis.domena.raporty.KomponentRaportu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RaportUI {

    private KomponentRaportu glownyKomponentRaportu;
    private final List<PrzyciskMenu> przyciskiMenu = new ArrayList<>();

    public RaportUI(KomponentRaportu glownyKomponentRaportu) {
        this.glownyKomponentRaportu = glownyKomponentRaportu;
    }

    public String zwrocZawartosc() {
        if (glownyKomponentRaportu == null) return "";
        return glownyKomponentRaportu.zwrocZawartosc();
    }

    public void setGlownyKomponentRaportu(KomponentRaportu glownyKomponentRaportu) {
        this.glownyKomponentRaportu = glownyKomponentRaportu;
    }

    public void dodajPrzycisk(PrzyciskMenu przyciskMenu) {
        przyciskiMenu.add(przyciskMenu);
    }

    public List<PrzyciskMenu> getPrzyciskiMenu() {
        return Collections.unmodifiableList(przyciskiMenu);
    }
}