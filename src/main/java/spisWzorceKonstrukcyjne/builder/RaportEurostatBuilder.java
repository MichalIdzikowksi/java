package spisWzorceKonstrukcyjne.builder;

public class RaportEurostatBuilder extends RaportBuilder {

    @Override
    public void zbudujBazeRaportu() {
        this.raport = new RaportEurostat();
        this.raport.zbudujBazeRaportu("Raport Eurostat", "EUROSTAT");
    }

    @Override
    public void dodajSekcje() {
        raport.dodajSekcje(new SekcjaEurostat("EU-POP"));
        raport.dodajSekcje(new SekcjaEurostat("EU-INFL"));
        raport.dodajSekcje(new SekcjaEurostat("EU-UNEMP"));
    }
}