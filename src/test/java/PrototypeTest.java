import org.junit.jupiter.api.Test;
import spisWzorceKonstrukcyjne.prototyp.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PrototypeTest {

    @Test
    void clonePowinienZwrocicNowyObiektOTakichSamychDanych() {
        DanePersonalne dane = new DanePersonalne("Jan", "Kowalski", List.of("A", "B"));
        Raport oryginal = new ZestawienieEurostat("PDF", dane);

        Raport kopia = oryginal.clone();

        assertNotNull(kopia);
        assertNotSame(oryginal, kopia);
        assertInstanceOf(ZestawienieEurostat.class, kopia);
        assertEquals("PDF", kopia.getFormat());

        ZestawienieEurostat kopiaEurostat = (ZestawienieEurostat) kopia;
        assertEquals(dane, kopiaEurostat.pobierzDanePersonalne());
    }

    @Test
    void clonePowinienBycDeepCopy() {
        DanePersonalne dane = new DanePersonalne("Jan", "Kowalski", List.of("A"));
        ZestawienieEurostat oryginal = new ZestawienieEurostat("XLSX", dane);

        ZestawienieEurostat kopia = (ZestawienieEurostat) oryginal.clone();

        assertNotSame(oryginal.pobierzDanePersonalne(), kopia.pobierzDanePersonalne());

        oryginal.pobierzDanePersonalne().dodajCeche("NOWA");

        assertEquals(List.of("A"), kopia.pobierzDanePersonalne().getCechy());
        assertEquals(List.of("A", "NOWA"), oryginal.pobierzDanePersonalne().getCechy());
    }

    @Test
    void managerPowinienZapisacKopieIDodacDoListy() {
        RaportManager manager = new RaportManager();
        Statystyk statystyk = new Statystyk(manager);

        Raport r1 = new ZestawienieEurostat("PDF",
                new DanePersonalne("Anna", "Nowak", List.of("C1")));

        manager.dodajRaport(r1);
        Raport kopia = statystyk.zapiszKopieRaportu(r1);

        assertEquals(2, manager.getRaporty().size());
        assertNotSame(r1, kopia);
        assertEquals(r1.getFormat(), kopia.getFormat());
    }
}