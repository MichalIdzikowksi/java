package spisWzorceKonstrukcyjne.Fabryka;

public abstract class RaportStatystycznyOsoby {

    protected final String format;

    protected RaportStatystycznyOsoby(String format) {
        this.format = format;
    }

    public String getFormat() {
        return format;
    }

    public abstract String generuj();
}