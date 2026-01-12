package spis.domena.uzytkownicy;

import spis.domena.spis.FormularzSpisowy;
import spis.domena.spis.Osoba;

import java.util.UUID;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ankieter extends Uzytkownik {
    private final List<OsobaSpisywana> przypisaneOsoby = new ArrayList<>();

    public Ankieter(String login, String haslo, String imie, String nazwisko) {
        super(login, haslo, imie, nazwisko);
    }

    public List<OsobaSpisywana> getPrzypisaneOsoby() {
        return Collections.unmodifiableList(przypisaneOsoby);
    }

    public DaneLogowania wygenerujDaneLogowania(OsobaSpisywana osoba) {
        String login = osoba.getPesel();
        String haslo = UUID.randomUUID().toString().substring(0, 8);

        osoba.ustawDaneLogowania(login, haslo);
        return new DaneLogowania(login, haslo);
    }

    public void usunOsobe(OsobaSpisywana osoba) {
        przypisaneOsoby.remove(osoba);
    }
    public void wypelnijFormularzZaOsobe(OsobaSpisywana osoba, FormularzSpisowy formularz)
    {
        osoba.przypiszFormularz(formularz);
    }
    public void przeslijFormularzZaOsobe(OsobaSpisywana osoba)
    {
        osoba.getFormularz().przeslij();
    }
    public void przypiszNowaOsobe(OsobaSpisywana osoba)
    {
        przypisaneOsoby.add(osoba);
    }
}
