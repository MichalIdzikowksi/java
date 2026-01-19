import org.junit.jupiter.api.Test;
import spisWzorceKonstrukcyjne.singleton.*;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class SpisSingletonTest {

    @Test
    void powinienZwracacTenSamObiektZaKazdymRazem() {
        Spis s1 = Spis.getSpis();
        Spis s2 = Spis.getSpis();

        assertNotNull(s1);
        assertSame(s1, s2, "Singleton powinien zwracać tę samą instancję");
    }

    @Test
    void zmianaPolaPowinnaBycWidocznaWInnymOdwolaniu() {
        Spis s1 = Spis.getSpis();
        s1.setStatus(Status.W_TRAKCIE);
        s1.setPlanowanaDataZakonczenia(LocalDate.of(2030, 1, 1));

        Spis s2 = Spis.getSpis();

        assertEquals(Status.W_TRAKCIE, s2.getStatus());
        assertEquals(LocalDate.of(2030, 1, 1), s2.getPlanowanaDataZakonczenia());
    }
}
