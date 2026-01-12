package spis.domena.uzytkownicy;

import spis.domena.raporty.*;
import spis.domena.spis.Spis;
import spis.serwisy.AgregatorStatystyczny;

public class Statystyk extends Uzytkownik {
    private final AgregatorStatystyczny agregator = new AgregatorStatystyczny();

    public Statystyk(String login, String haslo, String imie, String nazwisko) {
        super(login, haslo, imie, nazwisko);
    }

    private RaportStatystyczny generujRaport(TypRaportu typ, FormatRaportu format) {
        RaportFabryka raportFabryka = new RaportFabryka();
        return raportFabryka.utworzRaport(typ, format);
    }

    public String pobierzRaport(TypRaportu typ, FormatRaportu format) {
        return generujRaport(typ, format).generuj();
    }

    public void drukujRaport(TypRaportu typ, FormatRaportu format) {
        System.out.println(generujRaport(typ, format).generuj());
    }
}
