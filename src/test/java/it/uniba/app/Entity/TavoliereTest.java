package it.uniba.app.Entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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
        assertNotNull(tavolo, "Il tavoliere non dovrebbe essere nullo dopo l'inizializzazione");
    }

    @Test
    void testPosiziona() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        Coordinate coord = new Coordinate(0, 1);
        tavolo.posiziona(coord, Giocatore.P_BIANCA);
        assertEquals(Giocatore.P_BIANCA, tavolo.getCasella(coord),
        "La casella dovrebbe contenere la pedina bianca dopo la posizionamento");
    }

    @Test
    void testVuotoNonVuoto() {
        List<String> tavoliereVuoto = Tavoliere.vuoto();
        assertFalse(tavoliereVuoto.isEmpty(), "Il tavoliere vuoto non dovrebbe essere vuoto");
    }

    @Test
    void testVuotoGrandezza() {
        List<String> tavoliereVuoto = Tavoliere.vuoto();
        assertEquals(GRANDEZZATAVOLIERE, tavoliereVuoto.size(),
        "La grandezza del tavoliere vuoto dovrebbe essere " + GRANDEZZATAVOLIERE);
    }

    @Test
    void testMostraTavoliereNonVuoto() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        List<String> tavoliere = tavolo.mostraTavoliere();
        assertFalse(tavoliere.isEmpty(), "Il tavoliere mostrato non dovrebbe essere vuoto");
    }

    @Test
    void testMostraTavoliereGrandezza() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        List<String> tavoliere = tavolo.mostraTavoliere();
        assertEquals(GRANDEZZATAVOLIERE, tavoliere.size(),
        "La grandezza del tavoliere mostrato dovrebbe essere " + GRANDEZZATAVOLIERE);
    }

    @Test
    void testDisegnaQuadratoNonVuoto() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        Coordinate c = new Coordinate(0, 0);
        String[][] quadrato = tavolo.disegnaQuadrato(c, 2, Tavoliere.ANSI_YELLOW);
        assertTrue(quadrato.length != 0, "Il quadrato disegnato non dovrebbe essere vuoto");
    }

    @Test
    void testQualiMosseNonVuoto() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        List<String> mosse = tavolo.qualiMosse(Giocatore.P_NERA);
        assertFalse(mosse.isEmpty(), "La lista delle mosse non dovrebbe essere vuota");
    }

    @Test
    void testQualiMossePrimaRiga() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        List<String> mosse = tavolo.qualiMosse(Giocatore.P_NERA);
        assertEquals("    A   B   C   D   E   F   G  ", mosse.get(0),
        "La prima riga delle mosse dovrebbe essere corretta");
    }
    @Test
    void testQualiMosseterzaRiga() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        List<String> mosse = tavolo.qualiMosse(Giocatore.P_NERA);
        // Verifica la riga 2
        String riga2 = mosse.get(2);
        boolean contieneColori = riga2.contains(Tavoliere.ANSI_YELLOW) || riga2.contains(Tavoliere.ANSI_RED);
        assertEquals(true, contieneColori, "La riga 2 dovrebbe contenere colori per le mosse possibili");
    }
}
