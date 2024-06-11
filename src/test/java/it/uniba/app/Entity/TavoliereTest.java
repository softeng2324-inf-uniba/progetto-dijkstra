package it.uniba.app.Entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniba.application_package.Entity.Coordinate;
import it.uniba.application_package.Entity.Giocatore;
import it.uniba.application_package.Entity.Tavoliere;

class TavoliereTest {
    public static final int GRANDEZZATAVOLIERE = 17;
    private List<Coordinate> bloccate;

    @BeforeEach
    void setUp() {
        bloccate = new ArrayList<>();
    }

    @Test
    void testTavoliere() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        assertNotNull(tavolo);
    }

    @Test
    void testPosiziona() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        Coordinate coord = new Coordinate(0, 1);
        tavolo.posiziona(coord, Giocatore.P_BIANCA);
        assertEquals(Giocatore.P_BIANCA, tavolo.getCasella(coord));
    }

    @Test
    void testVuoto() {
        List<String> tavoliereVuoto = Tavoliere.vuoto();
        assertFalse(tavoliereVuoto.isEmpty());
        assertEquals(GRANDEZZATAVOLIERE, tavoliereVuoto.size());
    }

    @Test
    void testMostraTavoliere() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        List<String> tavoliere = tavolo.mostraTavoliere();
        assertFalse(tavoliere.isEmpty());
        assertEquals(GRANDEZZATAVOLIERE, tavoliere.size());
    }

    @Test
    void testDisegnaQuadrato() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        Coordinate c = new Coordinate(0, 0);
        String[][] quadrato = tavolo.disegnaQuadrato(c, 2, Tavoliere.ANSI_YELLOW);
        assertTrue(quadrato.length != 0);
    }

    @Test
    void testQualiMosse() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        List<String> mosse = tavolo.qualiMosse(Giocatore.P_NERA);
        assertFalse(mosse.isEmpty());
        assertEquals("    A   B   C   D   E   F   G  ", mosse.get(0)); // Prima riga corretta
    }
}
