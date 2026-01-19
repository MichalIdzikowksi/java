package spisWzorceKonstrukcyjne.Fabryka;

public abstract class RaportStatystycznyGospodarstwa {

    protected final String format;

    protected RaportStatystycznyGospodarstwa(String format) {
        this.format = format;
    }

    public String getFormat() {
        return format;
    }

    public abstract String generuj();
}
