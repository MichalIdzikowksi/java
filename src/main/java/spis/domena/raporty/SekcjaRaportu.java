package spis.domena.raporty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SekcjaRaportu implements KomponentRaportu {

    private final List<KomponentRaportu> komponentySekcji = new ArrayList<>();

    @Override
    public String zwrocZawartosc() {
        StringBuilder sb = new StringBuilder();
        for (KomponentRaportu k : komponentySekcji) {
            sb.append(k.zwrocZawartosc()).append(System.lineSeparator());
        }
        return sb.toString().trim();
    }

    public void dodajKomponent(KomponentRaportu komponent) {
        if (komponent == null) throw new IllegalArgumentException("komponent nie moze byc null");
        komponentySekcji.add(komponent);
    }

    public void usunKomponent(KomponentRaportu komponent) {
        komponentySekcji.remove(komponent);
    }

    public List<KomponentRaportu> getKomponentySekcji() {
        return Collections.unmodifiableList(komponentySekcji);
    }
}
