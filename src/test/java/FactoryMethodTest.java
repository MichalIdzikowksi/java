import org.junit.jupiter.api.Test;
import spis.domena.raporty.*;
import spisWzorceKonstrukcyjne.Fabryka.ZestawienieDanychOsobyGus;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class FactoryMethodTest
{
    @Test
    void sprawdzCzyInstancjaJestDanychPersonalnych()
    {
        RaportFabryka raportFabryka = new RaportFabryka();
        RaportStatystyczny raport = raportFabryka.utworzRaport(TypRaportu.DANE_PERSONALNE, FormatRaportu.CSV);
        assertInstanceOf(ZestawienieDanePersonalne.class, raport);

    }

    @Test
    void sprawdzCzyInstancjaJestZamieszkania()
    {
        RaportFabryka raportFabryka = new RaportFabryka();
        RaportStatystyczny raport = raportFabryka.utworzRaport(TypRaportu.ZAMIESZKANIE, FormatRaportu.TXT);
        assertInstanceOf(ZestawienieZamieszkania.class, raport);

    }
}