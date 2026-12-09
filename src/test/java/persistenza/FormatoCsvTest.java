package persistenza;

import java.util.Arrays;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;

public class FormatoCsvTest {

    @Test
    public void unisciCampiSemplici() {
        assertEquals("A1;Aula Magna;3", FormatoCsv.unisci(Arrays.asList("A1", "Aula Magna", "3")));
    }

    @Test
    public void unisciCampoNullDiventaVuoto() {
        assertEquals("A1;;3", FormatoCsv.unisci(Arrays.asList("A1", null, "3")));
    }

    @Test
    public void unisciCampoConSeparatoreTraVirgolette() {
        assertEquals("\"Analisi; modulo 1\";x", FormatoCsv.unisci(Arrays.asList("Analisi; modulo 1", "x")));
    }

    @Test
    public void unisciRaddoppiaVirgoletteInterne() {
        assertEquals("\"Corso \"\"Java\"\"\"", FormatoCsv.unisci(Arrays.asList("Corso \"Java\"")));
    }

    @Test
    public void dividiRigaSemplice() {
        assertEquals(Arrays.asList("A1", "Aula Magna", "3"), FormatoCsv.dividi("A1;Aula Magna;3"));
    }

    @Test
    public void dividiCampiVuoti() {
        assertEquals(Arrays.asList("", "", ""), FormatoCsv.dividi(";;"));
    }

    @Test
    public void dividiRigaVuota() {
        assertEquals(Arrays.asList(""), FormatoCsv.dividi(""));
    }

    @Test(expected = IllegalArgumentException.class)
    public void dividiVirgoletteNonChiuse() {
        FormatoCsv.dividi("\"aperto;x");
    }

    @Test
    public void unisciPoiDividiRestituisceGliStessiCampi() {
        List<String> campi = Arrays.asList("a;b", "c\"d", "", "e");
        assertEquals(campi, FormatoCsv.dividi(FormatoCsv.unisci(campi)));
    }
}
