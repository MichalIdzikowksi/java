package spis.domena.spis;

import spis.domena.StatusFormularza;
import spis.domena.Plec;
import java.time.LocalDateTime;
import java.util.UUID;

public class FormularzSpisowy {
    private final UUID idFormularza = UUID.randomUUID();
    private StatusFormularza status = StatusFormularza.ROBOCZY;
    private final LocalDateTime dataUtworzenia = LocalDateTime.now();
    private LocalDateTime dataWyslania;

    private String imie;
    private String nazwisko;
    private String pesel;
    private int wiek;
    private Plec plec;
    private String stanCywilny;
    private String krajUrodzenia;
    private String wyksztalcenie;
    private String statusZatrudnienia;
    private String narodowosc;
    private String wyznanie;
    private String adres;
    private String typBudynku;
    private int powierzchnia;
    private int liczbaPokoi;
    private String typPomieszczen;
    private String wyposazenieTechniczne;

    public UUID getIdFormularza() { return idFormularza; }
    public StatusFormularza getStatus() { return status; }
    public double getPowierzchnia() { return powierzchnia; }
    public int getLiczbaPokoi() { return liczbaPokoi; }
    public String getTypPomieszczen() { return typPomieszczen; }
    public String getWyposazenieTechniczne() { return wyposazenieTechniczne; }


    public void edytujDaneMieszkania(int powierzchnia, int liczbaPokoi, String typPomieszczen, String wyposazenieTechniczne) {
        if (status == StatusFormularza.WYSŁANY) {
            throw new IllegalStateException("Nie można edytować wysłanego formularza.");
        }
        this.powierzchnia = powierzchnia;
        this.liczbaPokoi = liczbaPokoi;
        this.typPomieszczen = typPomieszczen;
        this.wyposazenieTechniczne = wyposazenieTechniczne;
        this.status = StatusFormularza.ZAPISANY;
    }
    public void edytujDaneOsoby(String imie, String nazwisko, String pesel, int wiek, Plec plec, String stanCywilny, String krajUrodzenia,
            String wyksztalcenie, String statusZatrudnienia, String narodowosc, String wyznanie)
    {
        if (status == StatusFormularza.WYSŁANY) {
            throw new IllegalStateException("Nie można edytować wysłanego formularza.");
        }
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.pesel = pesel;
        this.wiek = wiek;
        this.plec = plec;
        this.stanCywilny = stanCywilny;
        this.krajUrodzenia = krajUrodzenia;
        this.wyksztalcenie = wyksztalcenie;
        this.statusZatrudnienia = statusZatrudnienia;
        this.narodowosc = narodowosc;
        this.wyznanie = wyznanie;
        this.status = StatusFormularza.ZAPISANY;
    }
    public void zapisz() {
        if (status == StatusFormularza.WYSŁANY) {
            throw new IllegalStateException("Nie można zapisać wysłanego formularza.");
        }
        this.status = StatusFormularza.ZAPISANY;
    }

    public boolean sprawdzPoprawnosc() {
        if(this.imie == null ||
        this.nazwisko == null ||
        this.pesel == null ||
        this.wiek == 0 ||
        this.plec == null ||
        this.stanCywilny == null ||
        this.krajUrodzenia == null ||
        this.wyksztalcenie == null ||
        this.statusZatrudnienia == null ||
        this.narodowosc == null ||
        this.wyznanie == null) {
            return false;
        }
        else
            return true;
    }

    public void przeslij() {
        if (!sprawdzPoprawnosc()) {
            throw new IllegalStateException("Formularz niepoprawny - nie można wysłać.");
        }
        Osoba osoba = new Osoba(pesel, adres, wiek, plec, stanCywilny, krajUrodzenia,
                wyksztalcenie, statusZatrudnienia, narodowosc, wyznanie);
        osoba.zapisz();
        GospodarstwoDomowe gospodarstwoDomowe = new GospodarstwoDomowe(adres, typBudynku, powierzchnia,
            liczbaPokoi, typPomieszczen, wyposazenieTechniczne, osoba);
        gospodarstwoDomowe.utworzGospodarstwo();
        this.status = StatusFormularza.WYSŁANY;
        this.dataWyslania = LocalDateTime.now();
    }
    public void wyswietlFormularz()
    {
        System.out.println("Imie: " + this.imie);
        System.out.println("Nazwisko: " + this.nazwisko);
        System.out.println("PESEL: " + this.pesel);
        System.out.println("Wiek: " + this.wiek);
        System.out.println("Plec: " + this.plec);
        System.out.println("Stan cywilny: " + this.stanCywilny);
        System.out.println("Kraj urodzenia: " + this.krajUrodzenia);
        System.out.println("Wyksztalcenie: " + this.wyksztalcenie);
        System.out.println("Status zatrudnienia: " + this.statusZatrudnienia);
        System.out.println("Narodowosc: " + this.narodowosc);
        System.out.println("Wyznanie: " + this.wyznanie);
        System.out.println("Powierzchnia: " + this.powierzchnia);
        System.out.println("Liczba pokoi: " + this.liczbaPokoi);
        System.out.println("Typ pomieszczen: " + this.typPomieszczen);
        System.out.println("Wyposazenie techniczne: " + this.wyposazenieTechniczne);
        System.out.println("Typ budynku: " + this.typBudynku);
    }
}
