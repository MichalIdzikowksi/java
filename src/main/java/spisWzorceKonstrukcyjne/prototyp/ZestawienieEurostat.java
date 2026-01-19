package spisWzorceKonstrukcyjne.prototyp;

public class ZestawienieEurostat extends Raport {

    private DanePersonalne danePersonalne;

    public ZestawienieEurostat(String format, DanePersonalne danePersonalne) {
        super(format);
        this.danePersonalne = danePersonalne;
    }

    public DanePersonalne pobierzDanePersonalne() {
        return danePersonalne;
    }

    public void ustawDanePersonalne(DanePersonalne danePersonalne) {
        this.danePersonalne = danePersonalne;
    }

    @Override
    public Raport clone() {
        DanePersonalne kopiaDanych = (danePersonalne == null) ? null : new DanePersonalne(danePersonalne);
        return new ZestawienieEurostat(this.format, kopiaDanych);
    }
}
