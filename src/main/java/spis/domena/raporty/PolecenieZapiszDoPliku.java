package spis.domena.raporty;
import spis.domena.raporty.RaportUI;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class PolecenieZapiszDoPliku implements Polecenie {

    private final RaportUI raport;
    private final Path sciezka;

    public PolecenieZapiszDoPliku(RaportUI raport, Path sciezka) {
        this.raport = raport;
        this.sciezka = sciezka;
    }

    @Override
    public void wykonaj() {
        try {
            Files.createDirectories(sciezka.getParent() != null ? sciezka.getParent() : Path.of("."));
            Files.writeString(sciezka, raport.zwrocZawartosc(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Nie udalo sie zapisac raportu do pliku: " + sciezka, e);
        }
    }
}
