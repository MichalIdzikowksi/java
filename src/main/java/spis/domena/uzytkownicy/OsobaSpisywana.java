package spis.domena.uzytkownicy;

import spis.domena.Plec;
import spis.domena.spis.FormularzSpisowy;

public class OsobaSpisywana extends Uzytkownik {
    private String pesel;
    private FormularzSpisowy formularz;
    private Plec plec;

    public OsobaSpisywana(String login, String haslo, String imie, String nazwisko, String pesel) {
        super(login, haslo, imie, nazwisko);
        this.pesel = pesel;
    }

    public String getPesel() { return pesel; }
    public FormularzSpisowy getFormularz() { return formularz; }

    public void przypiszFormularz(FormularzSpisowy formularz) {
        this.formularz = formularz;
    }

    public void ustawDaneLogowania(String login, String haslo) {
        this.login = login;
        this.haslo = haslo;
    }

}