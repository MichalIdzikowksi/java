package spisWzorceKonstrukcyjne.Fabryka;

public abstract class FabrykaRaporty {

    protected final String format;

    protected FabrykaRaporty(String format) {
        this.format = format;
    }

    public String getFormat() {
        return format;
    }

    public abstract RaportStatystycznyOsoby generujRaportOsoby();

    public abstract RaportStatystycznyGospodarstwa generujRaportGospodarstwa();
}
