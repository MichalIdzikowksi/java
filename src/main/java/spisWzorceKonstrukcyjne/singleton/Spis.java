package spisWzorceKonstrukcyjne.singleton;

import java.time.LocalDate;

public class Spis {

    private Status status;
    private LocalDate dataRozpoczecia;
    private LocalDate planowanaDataZakonczenia;

    private static Spis spis;

    private Spis() {
        this.status = Status.NOWY;
        this.dataRozpoczecia = LocalDate.now();
        this.planowanaDataZakonczenia = this.dataRozpoczecia.plusDays(30);
    }

    public static synchronized Spis getSpis() {
        if (spis == null) {
            spis = new Spis();
        }
        return spis;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getDataRozpoczecia() {
        return dataRozpoczecia;
    }

    public void setDataRozpoczecia(LocalDate dataRozpoczecia) {
        this.dataRozpoczecia = dataRozpoczecia;
    }

    public LocalDate getPlanowanaDataZakonczenia() {
        return planowanaDataZakonczenia;
    }

    public void setPlanowanaDataZakonczenia(LocalDate planowanaDataZakonczenia) {
        this.planowanaDataZakonczenia = planowanaDataZakonczenia;
    }
}