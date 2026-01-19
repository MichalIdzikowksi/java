package spisWzorceKonstrukcyjne.builder;


public class SekcjaGUS extends Sekcja {

    public SekcjaGUS(String idSekcji) {
        super(idSekcji);
    }

    @Override
    public String pobierzDane() {
        return "Dane z GUS dla sekcji: " + getIdSekcji();
    }
}
