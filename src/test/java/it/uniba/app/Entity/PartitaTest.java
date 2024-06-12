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
    void testGiocaNonInizializzato() {
        Partita game = Partita.gioca(coordinate);
        assertNotNull(game, "L'oggetto Partita non dovrebbe essere nullo");
    }

    @Test
    void testGiocaNonInizializzatoTempo() {
        Partita game = Partita.gioca(coordinate);
        assertNotNull(game.mostraTempo(), "Il timer dovrebbe essere inizializzato");
    }

    @Test
    void testGiocaNonInizializzatoGiocatore1() {
        Partita game = Partita.gioca(coordinate);
        assertNotNull(game.getGiocatore(0), "Il giocatore 1 dovrebbe essere inizializzato");
    }

    @Test
    void testGiocaNonInizializzatoGiocatore2() {
        Partita game = Partita.gioca(coordinate);
        assertNotNull(game.getGiocatore(1), "Il giocatore 2 dovrebbe essere inizializzato");
    }

    @Test
    void testGiocaInizializzazioneGiocatore1() {
        Partita game = Partita.gioca(coordinate);
        assertEquals("P1", game.getGiocatore(0).getNome(), "Il nome del giocatore 1 dovrebbe essere 'P1'");
    }

    @Test
    void testGiocaInizializzazioneGiocatore2() {
        Partita game = Partita.gioca(coordinate);
        assertEquals("P2", game.getGiocatore(1).getNome(), "Il nome del giocatore 2 dovrebbe essere 'P2'");
    }

    @Test
    void testGiocaInizializzazionePedinaNera() {
        Partita game = Partita.gioca(coordinate);
        assertEquals(Giocatore.P_NERA, game.getGiocatore(0).getPedina(),
        "Il colore del giocatore 1 dovrebbe essere 'P_NERA'");
    }

    @Test
    void testGiocaInizializzazionePedinaBianca() {
        Partita game = Partita.gioca(coordinate);
        assertEquals(Giocatore.P_BIANCA, game.getGiocatore(1).getPedina(),
        "Il colore del giocatore 2 dovrebbe essere 'P_BIANCA'");
    }

    @Test
    void testGiocaPartita() {
        assertNotNull(partita, "L'oggetto Partita non dovrebbe essere nullo");
    }

    @Test
    void testMostraTempo() {
        List<String> tempo = partita.mostraTempo();
        assertNotNull(tempo, "Il tempo non dovrebbe essere nullo");
    }

    @Test
    void testMostraTempoVuoto() {
        List<String> tempo = partita.mostraTempo();
        assertFalse(tempo.isEmpty(), "Il tempo non dovrebbe essere vuoto");
    }

    @Test
    void testAbbandona() {
        List<String> risultato = partita.abbandona();
        assertNotNull(risultato, "Il risultato non dovrebbe essere nullo");
    }

    @Test
    void testAbbandonaRisulatoEmpty() {
        List<String> risultato = partita.abbandona();
        assertFalse(risultato.isEmpty(), "Il risultato non dovrebbe essere vuoto");
    }

    @Test
    void testAbbandonaTavoliereEmpty() {
        assertTrue(partita.finePartitaSeTavolierePieno().isEmpty(), "Il tavoliere dovrebbe essere vuoto");
    }

    @Test
    void testQualiMosse() {
        List<String> mosse = partita.qualiMosse();
        assertNotNull(mosse, "Le mosse non dovrebbero essere nulle");
    }

    @Test
    void testQualiMosseEmpty() {
        List<String> mosse = partita.qualiMosse();
        assertFalse(mosse.isEmpty(), "Le mosse non dovrebbero essere vuote");
    }

    @Test
    void testMosseDisponibili() {
        assertFalse(partita.mosseDisponibili(), "Non dovrebbero esserci mosse disponibili");
    }

    @Test
    void testMosseDisponibiliFalse() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        for (int i = 0; i < Tavoliere.MAX_RIGHE; i++) {
            for (int j = 0; j < Tavoliere.MAX_COLONNE; j++) {
                tavolo.posiziona(new Coordinate(i, j), Giocatore.P_BIANCA);
            }
        }
        assertFalse(partita.mosseDisponibili(), "Non dovrebbero esserci mosse disponibili");
    }

    @Test
    void testTavoliere() {
        List<String> tavolo = partita.tavoliere();
        assertNotNull(tavolo, "Il tavolo non dovrebbe essere nullo");
    }

    @Test
    void testTavoliereEmpty() {
        List<String> tavolo = partita.tavoliere();
        assertFalse(tavolo.isEmpty(), "Il tavolo non dovrebbe essere vuoto");
    }

    @Test
    void testEseguiMossaValid() {
        Coordinate inizio = new Coordinate(0, 0);
        Coordinate fine = new Coordinate(1, 1);
        assertDoesNotThrow(() -> partita.eseguiMossa(inizio, fine), "La mossa valida non dovrebbe lanciare eccezioni");
    }

    @Test
    void testEseguiMossaInvalid() {
        Coordinate inizio = new Coordinate(0, CORDX);
        Coordinate fine = new Coordinate(0, CORDX_2);
        partita.getGiocatore(0).aumentaPedine();
        partita.getGiocatore(1).aumentaPedine();
        Tavoliere tavolo = new Tavoliere(bloccate);
        tavolo.posiziona(fine, Giocatore.P_BIANCA);
        assertThrows(IllegalAccessError.class, () -> partita.eseguiMossa(inizio, fine),
        "La mossa invalida dovrebbe lanciare IllegalAccessError");
    }

    @Test
    void testTavolierePieno() {
        assertFalse(partita.tavolierePieno(), "Il tavoliere non dovrebbe essere pieno");
    }

    @Test
    void testFinePartitaSeTavolierePieno() {
        List<String> fine = partita.finePartitaSeTavolierePieno();
        assertNotNull(fine, "La fine della partita non dovrebbe essere nulla");
    }

    @Test
    void testGeneraReportFinale() {
        List<String> report = partita.generaReportFinale();
        assertNotNull(report, "Il report finale non dovrebbe essere nullo");
    }

    @Test
    void testGetStorico() {
        List<String> storico = partita.getStorico();
        assertNotNull(storico, "Lo storico non dovrebbe essere nullo");
    }

    @Test
    void testInitialTurno() {
        assertEquals(0, partita.getTurno(), "Il turno iniziale dovrebbe essere 0");
    }

    @Test
    void testCambiaTurnoOnce() {
        partita.cambiaTurno();
        assertEquals(1, partita.getTurno(), "Il turno dovrebbe essere 1 dopo una modifica");
    }
}
