package spisWzorceKonstrukcyjne.prototyp;

public abstract class Raport {

    protected String format;

    protected Raport(String format) {
        this.format = format;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }
    public abstract Raport clone();
}
