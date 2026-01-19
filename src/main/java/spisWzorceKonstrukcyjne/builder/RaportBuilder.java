package spisWzorceKonstrukcyjne.builder;

public abstract class RaportBuilder {

    protected Raport raport;

    public Raport utworz() {
        return raport;
    }

    public abstract void zbudujBazeRaportu();

    public abstract void dodajSekcje();
}
