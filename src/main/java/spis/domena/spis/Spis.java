package spis.domena.spis;

import spis.domena.StatusSpisu;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Spis {
    private StatusSpisu status;
    private final LocalDate dataRozpoczecia;
    private final LocalDate planowanaDataZakonczenia;

    private final List<FormularzSpisowy> formularze = new ArrayList<>();

    public Spis(LocalDate dataRozpoczecia, LocalDate planowanaDataZakonczenia) {
        this.status = StatusSpisu.AKTYWNY;
        this.dataRozpoczecia = dataRozpoczecia;
        this.planowanaDataZakonczenia = planowanaDataZakonczenia;
    }

    public StatusSpisu getStatus() { return status; }
    public List<FormularzSpisowy> getFormularze() { return Collections.unmodifiableList(formularze); }

    public void dodajFormularz(FormularzSpisowy f) {
        if (status == StatusSpisu.ZATWIERDZONY) {
            throw new IllegalStateException("Spis jest zatwierdzony - nie można dodać formularza.");
        }
        formularze.add(f);
    }

    public void zakonczSpis() {
        this.status = StatusSpisu.ZAKOŃCZONY;
    }

    public void zatwierdz() {
        this.status = StatusSpisu.ZATWIERDZONY;
    }
}
