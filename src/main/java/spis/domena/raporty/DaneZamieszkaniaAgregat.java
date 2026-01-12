package spis.domena.raporty;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class DaneZamieszkaniaAgregat {
    private final long liczbaFormularzy;
    private final double sredniaPowierzchnia;
    private final double sredniaLiczbaPokoi;
    private final Map<String, Long> rozkladTypowPomieszczen;

    public DaneZamieszkaniaAgregat(long liczbaFormularzy,
                                   double sredniaPowierzchnia,
                                   double sredniaLiczbaPokoi,
                                   Map<String, Long> rozkladTypowPomieszczen) {
        this.liczbaFormularzy = liczbaFormularzy;
        this.sredniaPowierzchnia = sredniaPowierzchnia;
        this.sredniaLiczbaPokoi = sredniaLiczbaPokoi;
        this.rozkladTypowPomieszczen = new HashMap<>(rozkladTypowPomieszczen);
    }

    public long getLiczbaFormularzy() { return liczbaFormularzy; }
    public double getSredniaPowierzchnia() { return sredniaPowierzchnia; }
    public double getSredniaLiczbaPokoi() { return sredniaLiczbaPokoi; }
    public Map<String, Long> getRozkladTypowPomieszczen() {
        return Collections.unmodifiableMap(rozkladTypowPomieszczen);
    }
}
