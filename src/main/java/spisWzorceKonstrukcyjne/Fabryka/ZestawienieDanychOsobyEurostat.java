package spisWzorceKonstrukcyjne.Fabryka;

public class ZestawienieDanychOsobyEurostat extends RaportStatystycznyOsoby {

    private final String danePersonalne;

    public ZestawienieDanychOsobyEurostat(String format) {
        super(format);
        this.danePersonalne = "Dane personalne (EUROSTAT)";
    }

    public String pobierzDanePersonalneEurostat() {
        return danePersonalne;
    }

    @Override
    public String generuj() {
        return "Raport Osoby Eurostat [" + format + "]: " + danePersonalne;
    }
}
