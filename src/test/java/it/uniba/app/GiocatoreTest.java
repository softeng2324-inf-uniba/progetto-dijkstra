package it.uniba.app;

import it.uniba.application_package.Entity.Giocatore;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GiocatoreTest {

    @Test
    void testGetPlayers() {
        Giocatore[] players = Giocatore.getPlayers();
        assertEquals(2, players.length);
        assertEquals(Giocatore.P_NERA, players[0].getPedina());
        assertEquals(Giocatore.P_BIANCA, players[1].getPedina());
    }

    @Test
    void testAumentaPedine() {
        Giocatore player = new Giocatore("Player", Giocatore.P_NERA);
        player.aumentaPedine();
        assertEquals(3, player.getnumPedine());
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
