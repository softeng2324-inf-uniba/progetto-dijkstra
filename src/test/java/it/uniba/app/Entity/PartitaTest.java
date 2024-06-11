package it.uniba.app.Entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniba.application_package.Entity.Coordinate;
import it.uniba.application_package.Entity.Giocatore;
import it.uniba.application_package.Entity.Partita;
import it.uniba.application_package.Entity.Tavoliere;

class PartitaTest {
    public static final int CORDX = 5;
    public static final int CORDX_2 = 4;

    private Partita partita;
    private List<Coordinate> bloccate;
    private List<Coordinate> coordinate;

    @BeforeEach
    void setUp() {
        bloccate = new ArrayList<>();
        partita = Partita.gioca(bloccate);
        coordinate = new ArrayList<>();
        coordinate.add(new Coordinate(1, 1));
        coordinate.add(new Coordinate(2, 2));
    }
    @Test
    public void testGiocaInizializzazione() {
        Partita game = Partita.gioca(coordinate);

        // Verifica che l'oggetto partita non sia nullo
        assertNotNull(game, "L'oggetto Partita non dovrebbe essere nullo");

        // Verifica che il timer sia inizializzato
        assertNotNull(game.mostraTempo(), "Il timer dovrebbe essere inizializzato");
        // Verifica che i giocatori siano inizializzati correttamente
        assertNotNull(game.getGiocatore(0), "Il giocatore 1 dovrebbe essere inizializzato");
        assertNotNull(game.getGiocatore(1), "Il giocatore 2 dovrebbe essere inizializzato");

        assertEquals("P1", game.getGiocatore(0).getNome(), "Il nome del giocatore 1 dovrebbe essere 'P1'");
        assertEquals(Giocatore.P_NERA, game.getGiocatore(0).getPedina(),
        "Il colore del giocatore 1 dovrebbe essere 'P_NERA'");
        assertEquals("P2", game.getGiocatore(1).getNome(),
        "Il nome del giocatore 2 dovrebbe essere 'P2'");
        assertEquals(Giocatore.P_BIANCA, game.getGiocatore(1).getPedina(),
        "Il colore del giocatore 2 dovrebbe essere 'P_BIANCA'");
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
        Coordinate inizio = new Coordinate(0, CORDX);
        Coordinate fine = new Coordinate(0, CORDX_2);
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
