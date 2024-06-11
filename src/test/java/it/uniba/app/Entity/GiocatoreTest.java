package it.uniba.app.Entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

import it.uniba.application_package.Entity.Giocatore;

class GiocatoreTest {

    public static final int NUMPEDINEAUMENTATE = 3;
    @Test
    public void testGiocatoreCostruttore() {
        String nomeAtteso = "Player_1";
        char pedinaAttesa = 'x';
        int numeroPedineAtteso = 2;

        Giocatore giocatore = new Giocatore(nomeAtteso, pedinaAttesa);

        // Verifica che il nome sia stato inizializzato correttamente
        assertEquals(nomeAtteso, giocatore.getNome(), "Il nome del giocatore dovrebbe essere 'Player_1'");

        // Verifica che la pedina sia stata inizializzata correttamente
        assertEquals(pedinaAttesa, giocatore.getPedina(), "La pedina del giocatore dovrebbe essere 'X'");

        // Verifica che il numero di pedine sia stato inizializzato correttamente
        assertEquals(numeroPedineAtteso, giocatore.getnumPedine(), "Il numero di pedine dovrebbe essere 2");
    }
    @Test
    void testAumentaPedine() {
        Giocatore player = new Giocatore("Player", Giocatore.P_NERA);
        player.aumentaPedine();
        assertEquals(NUMPEDINEAUMENTATE, player.getnumPedine());
    }

    @Test
    void testDecrementaPedine() {
        Giocatore player = new Giocatore("Player", Giocatore.P_NERA);
        player.decrementaPedine();
        assertEquals(1, player.getnumPedine());
    }

    @Test
    void testIsGiocatore() {
        Giocatore player = new Giocatore("Player", Giocatore.P_NERA);
        assertTrue(Giocatore.isGiocatore(player, Giocatore.P_NERA));
        assertFalse(Giocatore.isGiocatore(player, Giocatore.P_BIANCA));
    }
}
