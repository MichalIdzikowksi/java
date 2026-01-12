package spis.domena.raporty;

public abstract class RaportStatystyczny {
    protected final FormatRaportu format;

    protected RaportStatystyczny(FormatRaportu format) {
        this.format = format;
    }

    public FormatRaportu getFormat() {
        return format;
    }
    public abstract String generuj();
}
