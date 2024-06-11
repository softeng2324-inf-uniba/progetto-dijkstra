package it.uniba.app;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniba.application_package.Entity.Coordinate;
import it.uniba.application_package.Entity.Giocatore;
import it.uniba.application_package.Entity.Tavoliere;

class TavoliereTest {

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
        assertEquals(17, tavoliereVuoto.size());
    }

    @Test
    void testMostraTavoliere() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        List<String> tavoliere = tavolo.mostraTavoliere();
        assertFalse(tavoliere.isEmpty());
        assertEquals(17, tavoliere.size());
    }

    @Test
    void testQualiMosse() {
        Tavoliere tavolo = new Tavoliere(bloccate);
        List<String> mosse = tavolo.qualiMosse(Giocatore.P_NERA);
        assertFalse(mosse.isEmpty());
        assertEquals("    A   B   C   D   E   F   G  ", mosse.get(0)); // Prima riga corretta
        assertEquals("1 #######1", mosse.get(2)); // Riga con caselle vuote corretta
        assertEquals("3 ##X#####", mosse.get(4)); // Riga con pedina 'X' e mosse possibili corretta
    }
}
