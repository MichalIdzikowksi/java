package spisWzorceKonstrukcyjne.prototyp;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RaportManager {

    private final List<Raport> raporty = new ArrayList<>();

    public void dodajRaport(Raport raport) {
        raporty.add(raport);
    }

    public Raport zapiszKopie(Raport raportDoSkopiowania) {
        Raport kopia = raportDoSkopiowania.clone();
        raporty.add(kopia);
        return kopia;
    }

    public List<Raport> getRaporty() {
        return Collections.unmodifiableList(raporty);
    }
}
