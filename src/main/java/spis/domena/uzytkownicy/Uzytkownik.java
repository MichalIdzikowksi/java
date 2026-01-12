package spis.domena.uzytkownicy;

import java.util.Objects;
import java.util.UUID;

public abstract class Uzytkownik {
    protected final UUID id;
    protected String login;
    protected String haslo;
    protected String imie;
    protected String nazwisko;

    protected Uzytkownik(String login, String haslo, String imie, String nazwisko) {
        this.id = UUID.randomUUID();
        this.login = Objects.requireNonNull(login);
        this.haslo = Objects.requireNonNull(haslo);
        this.imie = Objects.requireNonNull(imie);
        this.nazwisko = Objects.requireNonNull(nazwisko);
    }

    public UUID getId() { return id; }
    public String getLogin() { return login; }
    public String getImie() { return imie; }
    public String getNazwisko() { return nazwisko; }

    public boolean zaloguj(String login, String haslo) {
        return this.login.equals(login) && this.haslo.equals(haslo);
    }

    public void wyloguj() {
    }
}