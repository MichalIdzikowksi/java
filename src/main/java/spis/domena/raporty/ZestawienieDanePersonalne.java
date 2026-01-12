package spis.domena.raporty;


import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class ZestawienieDanePersonalne extends RaportStatystyczny {
    private DaneZamieszkaniaAgregat dane;

    public ZestawienieDanePersonalne(FormatRaportu format) {
        super(format);
        this.dane = new DaneZamieszkaniaAgregat(10, 50.0, 3.4, Map.of());
    }

    @Override
    public String generuj() {
        return switch (format) {
            case TXT -> generujTxt();
            case CSV -> generujCsv();
        };
    }

    private String generujTxt() {
        String rozklad = dane.getRozkladTypowPomieszczen().entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(e -> "- " + e.getKey() + ": " + e.getValue())
                .collect(Collectors.joining("\n"));

        return """
               RAPORT: Zestawienie Zamieszkania
               Liczba formularzy: %d
               Średnia powierzchnia: %.2f m2
               Średnia liczba pokoi: %.2f
               Rozkład typów pomieszczeń:
               %s
               """.formatted(
                dane.getLiczbaFormularzy(),
                dane.getSredniaPowierzchnia(),
                dane.getSredniaLiczbaPokoi(),
                rozklad.isBlank() ? "(brak danych)" : rozklad
        );
    }

    private String generujCsv() {
        // Prosty CSV: nagłówek + wiersz agregatów, a potem rozkład jako osobna sekcja
        StringBuilder sb = new StringBuilder();
        sb.append("liczba_formularzy,srednia_powierzchnia,srednia_liczba_pokoi\n");
        sb.append(dane.getLiczbaFormularzy()).append("|")
                .append(String.format("%.2f", dane.getSredniaPowierzchnia())).append("|")
                .append(String.format("%.2f", dane.getSredniaLiczbaPokoi())).append("\n\n");

        sb.append("typ_pomieszczen,liczba\n");
        dane.getRozkladTypowPomieszczen().entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> sb.append(e.getKey()).append(",").append(e.getValue()).append("\n"));

        return sb.toString();
    }
}
