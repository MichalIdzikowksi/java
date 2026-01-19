package spisWzorceKonstrukcyjne.builder;

public class SekcjaEurostat extends Sekcja {

    public SekcjaEurostat(String idSekcji) {
        super(idSekcji);
    }

    @Override
    public String pobierzDane() {
        return "Dane z Eurostat dla sekcji: " + getIdSekcji();
    }
}
