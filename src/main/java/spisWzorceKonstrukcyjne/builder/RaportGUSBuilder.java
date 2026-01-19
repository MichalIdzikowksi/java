package spisWzorceKonstrukcyjne.builder;

public class RaportGUSBuilder extends RaportBuilder {

    @Override
    public void zbudujBazeRaportu() {
        this.raport = new RaportGUS();
        this.raport.zbudujBazeRaportu("Raport GUS", "GUS");
    }

    @Override
    public void dodajSekcje() {
        raport.dodajSekcje(new SekcjaGUS("GUS-POP"));
        raport.dodajSekcje(new SekcjaGUS("GUS-GDP"));
    }
}
