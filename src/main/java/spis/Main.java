package spis;
import spis.domena.raporty.FormatRaportu;
import spis.domena.raporty.TypRaportu;
import spis.domena.spis.FormularzSpisowy;
import spis.domena.spis.Spis;
import spis.domena.uzytkownicy.AdministratorGUS;
import spis.domena.uzytkownicy.Ankieter;
import spis.domena.uzytkownicy.OsobaSpisywana;
import spis.domena.uzytkownicy.Statystyk;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Spis spis = new Spis(LocalDate.now(), LocalDate.now().plusDays(30));

        OsobaSpisywana osobaSpisywana = new OsobaSpisywana("test", "test2", "Jan", "Nowak", "123");
        FormularzSpisowy f1 = new FormularzSpisowy();
        osobaSpisywana.przypiszFormularz(f1);
        f1.edytujDaneMieszkania(50, 2, "mieszkanie", "pralka, internet");
        f1.wyswietlFormularz();
        //f1.przeslij();

        FormularzSpisowy f2 = new FormularzSpisowy();
        f2.edytujDaneMieszkania(80, 3, "dom", "zmywarka, internet, pralka");
        //f2.przeslij();

        spis.dodajFormularz(f1);
        spis.dodajFormularz(f2);

        Statystyk stat = new Statystyk("stat1", "haslo", "Jan", "Kowalski");

        stat.pobierzRaport(TypRaportu.ZAMIESZKANIE, FormatRaportu.TXT);
        stat.drukujRaport(TypRaportu.DANE_PERSONALNE, FormatRaportu.CSV);

        FormularzSpisowy f3 = new FormularzSpisowy();
        f3.edytujDaneMieszkania(80, 3, "dom", "zmywarka, internet, pralka");
        Ankieter ankieter = new Ankieter("test","test2","jan","nowak");
        OsobaSpisywana osobaSpisywana2 = new OsobaSpisywana("test", "test2", "Jan", "Nowak", "123");
        //ankieter.przypiszNowaOsobe(osobaSpisywana2);
        AdministratorGUS administratorGUS = new AdministratorGUS("test", "test2", "Jan", "Nowak");
        administratorGUS.dodajOsobeDoAnkietera(ankieter, osobaSpisywana2);
        ankieter.wypelnijFormularzZaOsobe(osobaSpisywana2,f3);
        osobaSpisywana2.getFormularz().wyswietlFormularz();
        administratorGUS.zatwierdzWynikSpisu(spis);
    }
}