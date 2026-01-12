package spis.domena.uzytkownicy;

import spis.domena.spis.Spis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AdministratorGUS extends Uzytkownik {
    private final List<Ankieter> ankieterzy = new ArrayList<>();
    private final List<OsobaSpisywana> osoby = new ArrayList<>();

    public AdministratorGUS(String login, String haslo, String imie, String nazwisko) {
        super(login, haslo, imie, nazwisko);
    }

    public List<Ankieter> getAnkieterzy() { return Collections.unmodifiableList(ankieterzy); }
    public List<OsobaSpisywana> getOsoby() { return Collections.unmodifiableList(osoby); }

    public void dodajAnkietera(Ankieter a) { ankieterzy.add(a); }
    public void dodajOsobeDoAnkietera(Ankieter ankieter, OsobaSpisywana osoba) {
        ankieter.przypiszNowaOsobe(osoba);
    }

    public void usunOsobeOdAnkietera(OsobaSpisywana osoba, Ankieter ankieter) {
        ankieter.usunOsobe(osoba);
    }

    public void zatwierdzWynikSpisu(Spis spis) {
        spis.zatwierdz();
    }
}
