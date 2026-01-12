package spis.serwisy;

import spis.domena.spis.FormularzSpisowy;
import spis.domena.raporty.*;

import java.util.*;
import java.util.stream.Collectors;

public class AgregatorStatystyczny {

    public DaneZamieszkaniaAgregat agregujZamieszkanie(List<FormularzSpisowy> formularze) {
        if (formularze == null || formularze.isEmpty()) {
            return new DaneZamieszkaniaAgregat(0, 0.0, 0.0, Map.of());
        }

        long n = formularze.size();

        double avgPow = formularze.stream()
                .mapToDouble(FormularzSpisowy::getPowierzchnia)
                .average().orElse(0.0);

        double avgPokoje = formularze.stream()
                .mapToInt(FormularzSpisowy::getLiczbaPokoi)
                .average().orElse(0.0);

        Map<String, Long> rozkladTypow = formularze.stream()
                .map(FormularzSpisowy::getTypPomieszczen)
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));

        return new DaneZamieszkaniaAgregat(n, avgPow, avgPokoje, rozkladTypow);
    }
}
