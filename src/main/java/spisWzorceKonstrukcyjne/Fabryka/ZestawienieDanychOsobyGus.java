package spisWzorceKonstrukcyjne.Fabryka;

public class ZestawienieDanychOsobyGus extends RaportStatystycznyOsoby {

    private final String danePersonalne;

    public ZestawienieDanychOsobyGus(String format) {
        super(format);
        this.danePersonalne = "Dane personalne (GUS)";
    }

    public String pobierzDanePersonalneGus() {
        return danePersonalne;
    }

    @Override
    public String generuj() {
        return "Raport Osoby GUS [" + format + "]: " + danePersonalne;
    }
}
