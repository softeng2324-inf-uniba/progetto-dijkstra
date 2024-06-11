package it.uniba.app;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniba.application_package.Entity.Coordinate;
import it.uniba.application_package.Entity.Giocatore;
import it.uniba.application_package.Entity.Partita;
import it.uniba.application_package.Entity.Tavoliere;

class PartitaTest {

    private Partita partita;
    private List<Coordinate> bloccate;

    @BeforeEach
    void setUp() {
        bloccate = new ArrayList<>();
        partita = Partita.gioca(bloccate);
    }

    @Test
    void testGioca() {
        assertNotNull(partita);
        assertNotNull(partita.getGiocatore(0));
        assertNotNull(partita.getGiocatore(1));
    }

    @Test
    void testMostraTempo() {
        List<String> tempo = partita.mostraTempo();
        assertNotNull(tempo);
        assertFalse(tempo.isEmpty());
    }

    @Test
    void testAbbandona() {
        List<String> risultato = partita.abbandona();
        assertNotNull(risultato);
        assertFalse(risultato.isEmpty());
        assertTrue(partita.finePartitaSeTavolierePieno().isEmpty());
    }

    @Test
    void testQualiMosse() {
        List<String> mosse = partita.qualiMosse();
        assertNotNull(mosse);
        assertFalse(mosse.isEmpty());
    }

    @Test
    void testMosseDisponibili() {
        boolean disponibili = partita.mosseDisponibili();
        assertFalse(disponibili);
        //Simulazione con nessuna mossa Disponibile
        Tavoliere tavolo = new Tavoliere(bloccate);
        for (int i = 0; i < Tavoliere.MAX_RIGHE; i++) {
            for (int j = 0; j < Tavoliere.MAX_COLONNE; j++) {
                tavolo.posiziona(new Coordinate(i, j), Giocatore.P_BIANCA);
            }
        }
        assertFalse(partita.mosseDisponibili());
    }

    @Test
    void testTavoliere() {
        List<String> tavolo = partita.tavoliere();
        assertNotNull(tavolo);
        assertFalse(tavolo.isEmpty());
    }

    @Test
    void testEseguiMossaValid() {
        Coordinate inizio = new Coordinate(0, 0);
        Coordinate fine = new Coordinate(1, 1);
        assertDoesNotThrow(() -> partita.eseguiMossa(inizio, fine));
    }

    @Test
    void testEseguiMossaInvalid() {
        Coordinate inizio = new Coordinate(0, 5);
        Coordinate fine = new Coordinate(0, 4);
        partita.getGiocatore(0).aumentaPedine();
        partita.getGiocatore(1).aumentaPedine();
        Tavoliere tavolo = new Tavoliere(bloccate);
        tavolo.posiziona(fine, Giocatore.P_BIANCA);
        assertThrows(IllegalAccessError.class, () -> partita.eseguiMossa(inizio, fine));
    }

    @Test
    void testTavolierePieno() {
        boolean pieno = partita.tavolierePieno();
        assertFalse(pieno);
    }

    @Test
    void testFinePartitaSeTavolierePieno() {
        List<String> fine = partita.finePartitaSeTavolierePieno();
        assertNotNull(fine);
    }

    @Test
    void testGeneraReportFinale() {
        List<String> report = partita.generaReportFinale();
        assertNotNull(report);
    }

    @Test
    void testGetStorico() {
        List<String> storico = partita.getStorico();
        assertNotNull(storico);
    }
}
