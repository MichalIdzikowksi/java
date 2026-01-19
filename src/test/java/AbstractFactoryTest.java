import org.junit.jupiter.api.Test;
import spisWzorceKonstrukcyjne.Fabryka.*;


import static org.junit.jupiter.api.Assertions.*;

class AbstractFactoryTest {

    @Test
    void fabrykaGusPowinnaTworzycProduktyGusIZachowacFormat() {
        FabrykaRaporty fabryka = new RaportFabrykaGUS("PDF");

        RaportStatystycznyOsoby osoby = fabryka.generujRaportOsoby();
        RaportStatystycznyGospodarstwa gosp = fabryka.generujRaportGospodarstwa();

        assertInstanceOf(ZestawienieDanychOsobyGus.class, osoby);
        assertInstanceOf(ZestawienieGospodarstwaGus.class, gosp);

        assertEquals("PDF", osoby.getFormat());
        assertEquals("PDF", gosp.getFormat());

        assertTrue(osoby.generuj().contains("GUS"));
        assertTrue(gosp.generuj().contains("GUS"));
    }

    @Test
    void fabrykaEurostatPowinnaTworzycProduktyEurostatIZachowacFormat() {
        FabrykaRaporty fabryka = new RaportFabrykaEurostat("XLSX");

        RaportStatystycznyOsoby osoby = fabryka.generujRaportOsoby();
        RaportStatystycznyGospodarstwa gosp = fabryka.generujRaportGospodarstwa();

        assertInstanceOf(ZestawienieDanychOsobyEurostat.class, osoby);
        assertInstanceOf(ZestawienieGospodarstwaEurostat.class, gosp);

        assertEquals("XLSX", osoby.getFormat());
        assertEquals("XLSX", gosp.getFormat());

        assertTrue(osoby.generuj().contains("Eurostat"));
        assertTrue(gosp.generuj().contains("Eurostat"));
    }
}
