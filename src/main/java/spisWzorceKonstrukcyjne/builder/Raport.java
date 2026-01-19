package spisWzorceKonstrukcyjne.builder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Raport {

    private String tytul;
    private String zrodlo;
    protected final List<Sekcja> sekcje = new ArrayList<>();

    protected void zbudujBazeRaportu(String tytul, String zrodlo) {
        this.tytul = tytul;
        this.zrodlo = zrodlo;
    }

    public void dodajSekcje(Sekcja sekcja) {
        sekcje.add(sekcja);
    }

    public String getTytul() {
        return tytul;
    }

    public String getZrodlo() {
        return zrodlo;
    }

    public List<Sekcja> getSekcje() {
        return Collections.unmodifiableList(sekcje);
    }
}
