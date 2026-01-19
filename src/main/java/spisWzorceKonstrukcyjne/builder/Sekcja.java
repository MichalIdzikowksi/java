package spisWzorceKonstrukcyjne.builder;

public abstract class Sekcja {

    private final String idSekcji;

    protected Sekcja(String idSekcji) {
        this.idSekcji = idSekcji;
    }

    public String getIdSekcji() {
        return idSekcji;
    }

    public abstract String pobierzDane();
}
