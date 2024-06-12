package it.uniba.app.Entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniba.application_package.Entity.Coordinate;
import it.uniba.application_package.Entity.Giocatore;
import it.uniba.application_package.Entity.Salto;
import it.uniba.application_package.Entity.Tavoliere;

class SaltoTest {

    private Tavoliere tavolo;
    private Giocatore giocatore;

    @BeforeEach
    void setUp() {
        List<Coordinate> bloccate = new ArrayList<>();
        tavolo = new Tavoliere(bloccate);
        giocatore = new Giocatore("Player", Giocatore.P_NERA);
    }

    @Test
    void testSaltoCostruttoreInizioMossa() {
        Coordinate inizioMossaAttesa = new Coordinate(0, 0);
        Coordinate fineMossaAttesa = new Coordinate(2, 2);
        String tempoGiocoAtteso = "10:00";
        Giocatore autoreAtteso = new Giocatore("Player_1", 'X');

        Salto salto = new Salto(inizioMossaAttesa, fineMossaAttesa, tempoGiocoAtteso, autoreAtteso);

        // Verifica che inizioMossa sia stato inizializzato correttamente
        assertEquals(inizioMossaAttesa, salto.getInizioMossa(), "L'inizio della mossa dovrebbe essere (0, 0)");
    }

    @Test
    void testSaltoCostruttoreFineMossa() {
        Coordinate inizioMossaAttesa = new Coordinate(0, 0);
        Coordinate fineMossaAttesa = new Coordinate(2, 2);
        String tempoGiocoAtteso = "10:00";
        Giocatore autoreAtteso = new Giocatore("Player_1", 'X');

        Salto salto = new Salto(inizioMossaAttesa, fineMossaAttesa, tempoGiocoAtteso, autoreAtteso);

        // Verifica che fineMossa sia stato inizializzato correttamente
        assertEquals(fineMossaAttesa, salto.getFineMossa(), "La fine della mossa dovrebbe essere (2, 2)");
    }

    @Test
    void testSaltoCostruttoreTempoGioco() {
        Coordinate inizioMossaAttesa = new Coordinate(0, 0);
        Coordinate fineMossaAttesa = new Coordinate(2, 2);
        String tempoGiocoAtteso = "10:00";
        Giocatore autoreAtteso = new Giocatore("Player_1", 'X');

        Salto salto = new Salto(inizioMossaAttesa, fineMossaAttesa, tempoGiocoAtteso, autoreAtteso);
        // Verifica che tempoGioco sia stato inizializzato correttamente
        assertEquals(tempoGiocoAtteso, salto.getTempoGioco(), "Il tempo di gioco dovrebbe essere '10:00'");
    }

    @Test
    void testSaltoCostruttoreAutore() {
        Coordinate inizioMossaAttesa = new Coordinate(0, 0);
        Coordinate fineMossaAttesa = new Coordinate(2, 2);
        String tempoGiocoAtteso = "10:00";
        Giocatore autoreAtteso = new Giocatore("Player_1", 'X');

        Salto salto = new Salto(inizioMossaAttesa, fineMossaAttesa, tempoGiocoAtteso, autoreAtteso);
        // Verifica che autore sia stato inizializzato correttamente
        assertEquals(autoreAtteso, salto.getAutore(), "L'autore dovrebbe essere 'Player_1' con pedina 'X'");
    }

    @Test
    void testFaiMossaValidCasellaVuota() {
        Coordinate inizio = new Coordinate(0, 0);
        Coordinate fine = new Coordinate(2, 2);
        Salto mossa = new Salto(inizio, fine, "00:01", giocatore);

        mossa.faiMossa(tavolo);

        assertEquals(' ', tavolo.getCasella(inizio), "La casella di inizio dovrebbe essere vuota dopo la mossa");
    }

    @Test
    void testFaiMossaValidCasellaPedina() {
        Coordinate inizio = new Coordinate(0, 0);
        Coordinate fine = new Coordinate(2, 2);
        Salto mossa = new Salto(inizio, fine, "00:01", giocatore);

        mossa.faiMossa(tavolo);

        assertEquals(Giocatore.P_NERA, tavolo.getCasella(fine),
        "La casella di fine dovrebbe contenere la pedina del giocatore");
    }

    @Test
    void testFaiMossaInvalid() {
        Coordinate inizio = new Coordinate(0, 0);
        Coordinate fine = new Coordinate(2, 2);
        Salto mossa = new Salto(inizio, fine, "00:01", giocatore);

        tavolo.posiziona(fine, Giocatore.P_BIANCA);

        assertThrows(RuntimeException.class, () -> {
            mossa.faiMossa(tavolo);
        }, "Dovrebbe essere lanciata un'eccezione quando la casella di fine è già occupata");
    }
}
