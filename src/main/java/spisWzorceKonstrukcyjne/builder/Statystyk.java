package spisWzorceKonstrukcyjne.builder;

public class Statystyk {

    public Raport generujRaportUI(RaportBuilder builder) {
        builder.zbudujBazeRaportu();
        builder.dodajSekcje();
        return builder.utworz();
    }
}
