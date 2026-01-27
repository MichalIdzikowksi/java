import spis.domena.raporty.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompositePatternTest {

    @Test
    void sekcjaPowinnaSkleicZawartoscDzieci() {
        SekcjaRaportu sekcja = new SekcjaRaportu();
        sekcja.dodajKomponent(new KomponentGUSDanePersonalne());
        sekcja.dodajKomponent(new KomponentEurostatDanePersonalne());

        String content = sekcja.zwrocZawartosc();

        assertTrue(content.contains("GUS"));
        assertTrue(content.contains("EUROSTAT"));
    }

    @Test
    void zagniezdzoneSekcjePowinnyDzialacRekurencyjnie() {
        SekcjaRaportu root = new SekcjaRaportu();
        SekcjaRaportu child = new SekcjaRaportu();

        child.dodajKomponent(new KomponentGUSDanePersonalne());
        root.dodajKomponent(child);
        String content = root.zwrocZawartosc();

        assertTrue(content.contains("GUS"));
    }

    @Test
    void usuniecieKomponentuPowinnoZmienicWynik() {
        SekcjaRaportu sekcja = new SekcjaRaportu();
        KomponentRaportu gus = new KomponentGUSDanePersonalne();

        sekcja.dodajKomponent(gus);
        assertTrue(sekcja.zwrocZawartosc().contains("GUS"));

        sekcja.usunKomponent(gus);

        assertEquals("", sekcja.zwrocZawartosc());
    }
}
