package spis.domena.raporty;

public class RaportFabryka {
    public RaportFabryka()
    {

    }
    public RaportStatystyczny utworzRaport(TypRaportu typ, FormatRaportu format)
    {
        switch (typ) {
            case ZAMIESZKANIE:
                return new ZestawienieZamieszkania(format);
            case DANE_PERSONALNE:
                return new ZestawienieDanePersonalne(format);
            default:
                throw new IllegalStateException("Nie ma takiego typu raportu.");
        }
    }
}
