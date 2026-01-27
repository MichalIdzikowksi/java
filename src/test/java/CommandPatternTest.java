import spis.domena.raporty.*;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class CommandPatternTest {

    @Test
    void przyciskMenuPowinienWywolacPolecenie() {
        final boolean[] executed = {false};

        Polecenie cmd = () -> executed[0] = true;
        PrzyciskMenu przycisk = new PrzyciskMenu(cmd);

        przycisk.kliknij();

        assertTrue(executed[0]);
    }

    @Test
    void poleceniePowinnoMocBycZmienioneWTrakcieDzialania() {
        final int[] counter = {0};

        Polecenie cmd1 = () -> counter[0] += 1;
        Polecenie cmd2 = () -> counter[0] += 10;

        PrzyciskMenu przycisk = new PrzyciskMenu(cmd1);

        przycisk.kliknij();
        przycisk.ustawPolecenie(cmd2);
        przycisk.kliknij();

        assertEquals(11, counter[0]);
    }

    @Test
    void polecenieZapiszDoPlikuPowinnoZapisacZawartoscZReportUI() throws Exception {
        SekcjaRaportu root = new SekcjaRaportu();

        KomponentRaportu leaf = new KomponentRaportu() {
            @Override
            public String zwrocZawartosc() {
                return "TEST-REPORT";
            }
        };
        root.dodajKomponent(leaf);

        RaportUI reportUI = new RaportUI(root);

        Path tmpFile = Files.createTempFile("report-ui", ".txt");

        PolecenieZapiszDoPliku cmd = new PolecenieZapiszDoPliku(reportUI, tmpFile);

        PrzyciskMenu przycisk = new PrzyciskMenu(cmd);

        przycisk.kliknij();

        String saved = Files.readString(tmpFile);
        assertTrue(saved.contains("TEST-REPORT"));
    }
}
