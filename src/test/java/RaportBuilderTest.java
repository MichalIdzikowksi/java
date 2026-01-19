import org.junit.jupiter.api.Test;
import spisWzorceKonstrukcyjne.builder.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RaportBuilderTest {

    @Test
    void powinienZbudowacRaportGUS() {
        Statystyk director = new Statystyk();
        RaportBuilder builder = new RaportGUSBuilder();

        Raport raport = director.generujRaportUI(builder);

        assertNotNull(raport);
        assertInstanceOf(RaportGUS.class, raport);

        assertEquals("Raport GUS", raport.getTytul());
        assertEquals("GUS", raport.getZrodlo());

        List<Sekcja> sekcje = raport.getSekcje();
        assertEquals(2, sekcje.size());

        assertTrue(sekcje.get(0) instanceof SekcjaGUS);
        assertTrue(sekcje.get(1) instanceof SekcjaGUS);

        assertEquals("GUS-POP", sekcje.get(0).getIdSekcji());
        assertEquals("Dane z GUS dla sekcji: GUS-POP", sekcje.get(0).pobierzDane());
    }

    @Test
    void powinienZbudowacRaportEurostat() {
        Statystyk director = new Statystyk();
        RaportBuilder builder = new RaportEurostatBuilder();

        Raport raport = director.generujRaportUI(builder);

        assertNotNull(raport);
        assertInstanceOf(RaportEurostat.class, raport);

        assertEquals("Raport Eurostat", raport.getTytul());
        assertEquals("EUROSTAT", raport.getZrodlo());

        List<Sekcja> sekcje = raport.getSekcje();
        assertEquals(3, sekcje.size());

        for (Sekcja s : sekcje) {
            assertInstanceOf(SekcjaEurostat.class, s);
            assertTrue(s.pobierzDane().startsWith("Dane z Eurostat dla sekcji: "));
        }

        assertEquals("EU-POP", sekcje.get(0).getIdSekcji());
        assertEquals("EU-INFL", sekcje.get(1).getIdSekcji());
        assertEquals("EU-UNEMP", sekcje.get(2).getIdSekcji());
    }

    @Test
    void dwaWywolaniaPowinnyDacDwaRozneObiektyRaportu() {
        Statystyk director = new Statystyk();
        RaportBuilder builder = new RaportGUSBuilder();

        Raport r1 = director.generujRaportUI(builder);
        Raport r2 = director.generujRaportUI(new RaportGUSBuilder());

        assertNotSame(r1, r2);
        assertNotSame(r1.getSekcje(), r2.getSekcje());
        assertEquals(r1.getSekcje().size(), r2.getSekcje().size());
    }
}