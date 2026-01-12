package spis.domena.spis;

import spis.domena.uzytkownicy.OsobaSpisywana;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class GospodarstwoDomowe {
    private final UUID id = UUID.randomUUID();
    private final String adres;
    private int liczbaOsob;
    private String typBudynku;
    private int powierzchniaMieszkania;
    private int liczbaPokoi;
    private String typPomieszczenia;
    private String wyposazenieTechniczne;
    private Osoba nowaOsoba;

    private List<Osoba> osoby = new ArrayList<>();

    public GospodarstwoDomowe(String adres, String typBudynku, int powierzchniaMieszkania,
                              int liczbaPokoi, String typPomieszczenia, String wyposazenieTechniczne, Osoba nowaOsoba) {
        this.adres = adres;
        this.typBudynku = typBudynku;
        this.powierzchniaMieszkania = powierzchniaMieszkania;
        this.liczbaPokoi = liczbaPokoi;
        this.typPomieszczenia = typPomieszczenia;
        this.wyposazenieTechniczne = wyposazenieTechniczne;
        this.nowaOsoba = nowaOsoba;
    }

    public String getAdres() { return adres; }
    public List<Osoba> getOsoby() { return Collections.unmodifiableList(osoby); }

    public void przypiszOsobe() {
        osoby.add(nowaOsoba);
        liczbaOsob = osoby.size();
    }
    public boolean czyJuzIstnieje()
    {
        return false;
    }
    public void utworzGospodarstwo() {
        if (czyJuzIstnieje() == false) {
            System.out.println("utworzono");
        }
        else{
            przypiszOsobe();
        }
    }
}