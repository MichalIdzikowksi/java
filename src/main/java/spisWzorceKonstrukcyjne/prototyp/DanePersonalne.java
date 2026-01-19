package spisWzorceKonstrukcyjne.prototyp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class DanePersonalne {
    private String imie;
    private String nazwisko;
    private final List<String> cechy = new ArrayList<>();

    public DanePersonalne(String imie, String nazwisko, List<String> cechy) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        if (cechy != null) this.cechy.addAll(cechy);
    }

    public DanePersonalne(DanePersonalne other) {
        this(other.imie, other.nazwisko, other.cechy);
    }

    public String getImie() { return imie; }
    public String getNazwisko() { return nazwisko; }

    public void setImie(String imie) { this.imie = imie; }
    public void setNazwisko(String nazwisko) { this.nazwisko = nazwisko; }

    public List<String> getCechy() {
        return Collections.unmodifiableList(cechy);
    }

    public void dodajCeche(String cecha) {
        cechy.add(cecha);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DanePersonalne that)) return false;
        return Objects.equals(imie, that.imie)
                && Objects.equals(nazwisko, that.nazwisko)
                && Objects.equals(cechy, that.cechy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(imie, nazwisko, cechy);
    }
}
