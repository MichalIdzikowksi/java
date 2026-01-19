package spisWzorceKonstrukcyjne.prototyp;

public class Statystyk {

    private final RaportManager raportManager;

    public Statystyk(RaportManager raportManager) {
        this.raportManager = raportManager;
    }

    public Raport zapiszKopieRaportu(Raport raport) {
        return raportManager.zapiszKopie(raport);
    }
}
