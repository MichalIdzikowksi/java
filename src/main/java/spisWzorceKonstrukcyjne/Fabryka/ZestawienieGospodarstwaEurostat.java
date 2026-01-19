package spisWzorceKonstrukcyjne.Fabryka;

public class ZestawienieGospodarstwaEurostat extends RaportStatystycznyGospodarstwa {

    private final String daneGospodarstwa;

    public ZestawienieGospodarstwaEurostat(String format) {
        super(format);
        this.daneGospodarstwa = "Dane gospodarstwa (EUROSTAT)";
    }

    public String pobierzDaneGospodarstwaEurostat() {
        return daneGospodarstwa;
    }

    @Override
    public String generuj() {
        return "Raport Gospodarstwa Eurostat [" + format + "]: " + daneGospodarstwa;
    }
}
