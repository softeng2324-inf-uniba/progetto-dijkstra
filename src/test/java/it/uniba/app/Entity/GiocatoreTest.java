package it.uniba.app.Entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

import it.uniba.application_package.Entity.Giocatore;

class GiocatoreTest {

    public static final int NUM_PEDINE_AUMENTATE = 3;

    @Test
    void testGiocatoreCostruttoreNome() {
        String nomeAtteso = "Player_1";
        char pedinaAttesa = 'x';
        Giocatore giocatore = new Giocatore(nomeAtteso, pedinaAttesa);

        assertEquals(nomeAtteso, giocatore.getNome(), "Il nome del giocatore dovrebbe essere 'Player_1'");
    }
    @Test
    void testGiocatoreCostruttorePedinaAttesa() {
        String nomeAtteso = "Player_1";
        char pedinaAttesa = 'x';

        Giocatore giocatore = new Giocatore(nomeAtteso, pedinaAttesa);
        assertEquals(pedinaAttesa, giocatore.getPedina(), "La pedina del giocatore dovrebbe essere 'X'");
    }
    @Test
    void testGiocatoreCostruttoreNumeroPedine() {
        String nomeAtteso = "Player_1";
        char pedinaAttesa = 'x';
        int numeroPedineAtteso = 2;

        Giocatore giocatore = new Giocatore(nomeAtteso, pedinaAttesa);

        assertEquals(numeroPedineAtteso, giocatore.getnumPedine(), "Il numero di pedine dovrebbe essere 2");
    }

    @Test
    void testAumentaPedine() {
        Giocatore player = new Giocatore("Player", Giocatore.P_NERA);
        player.aumentaPedine();
        assertEquals(NUM_PEDINE_AUMENTATE, player.getnumPedine(), "Il numero di pedine dovrebbe essere incrementato");
    }

    @Test
    void testDecrementaPedine() {
        Giocatore player = new Giocatore("Player", Giocatore.P_NERA);
        player.decrementaPedine();
        assertEquals(1, player.getnumPedine(), "Il numero di pedine dovrebbe essere decrementato");
    }

    @Test
    void testIsGiocatoreTrue() {
        Giocatore player = new Giocatore("Player", Giocatore.P_NERA);
        assertTrue(Giocatore.isGiocatore(player, Giocatore.P_NERA), "Dovrebbe essere un giocatore nero");
    }
    @Test
    void testIsGiocatoreFalse() {
        Giocatore player = new Giocatore("Player", Giocatore.P_NERA);
        assertFalse(Giocatore.isGiocatore(player, Giocatore.P_BIANCA), "Non dovrebbe essere un giocatore bianco");
    }
}
