package spisWzorceKonstrukcyjne.Fabryka;


public class ZestawienieGospodarstwaGus extends RaportStatystycznyGospodarstwa {

    private final String daneGospodarstwa;

    public ZestawienieGospodarstwaGus(String format) {
        super(format);
        this.daneGospodarstwa = "Dane gospodarstwa (GUS)";
    }

    public String pobierzDaneGospodarstwaGus() {
        return daneGospodarstwa;
    }

    @Override
    public String generuj() {
        return "Raport Gospodarstwa GUS [" + format + "]: " + daneGospodarstwa;
    }
}
