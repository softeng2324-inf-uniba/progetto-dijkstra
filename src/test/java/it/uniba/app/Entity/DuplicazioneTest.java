package it.uniba.app.Entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.uniba.application_package.Entity.Coordinate;
import it.uniba.application_package.Entity.Duplicazione;
import it.uniba.application_package.Entity.Giocatore;
import it.uniba.application_package.Entity.Tavoliere;

class DuplicazioneTest {

    private Tavoliere tavolo;
    private Giocatore giocatore;

    @BeforeEach
    void setUp() {
        List<Coordinate> bloccate = new ArrayList<>();
        tavolo = new Tavoliere(bloccate);
        giocatore = new Giocatore("Player", Giocatore.P_NERA);
    }

    @Test
    void testDuplicazioneCostruttore() {
        Coordinate inizioMossaAttesa = new Coordinate(0, 0);
        Duplicazione duplicazione = new Duplicazione(inizioMossaAttesa, null, null, null);
        assertEquals(inizioMossaAttesa, duplicazione.getInizioMossa(), "L'inizio della mossa dovrebbe essere (0, 0)");
    }

    @Test
    void testDuplicazioneCostruttore2() {
        Coordinate fineMossaAttesa = new Coordinate(1, 1);
        Duplicazione duplicazione = new Duplicazione(null, fineMossaAttesa, null, null);
        assertEquals(fineMossaAttesa, duplicazione.getFineMossa(), "La fine della mossa dovrebbe essere (1, 1)");
    }

    @Test
    void testDuplicazioneCostruttore3() {
        String tempoGiocoAtteso = "10:00";
        Duplicazione duplicazione = new Duplicazione(null, null, tempoGiocoAtteso, null);
        assertEquals(tempoGiocoAtteso, duplicazione.getTempoGioco(), "Il tempo di gioco dovrebbe essere '10:00'");
    }

    @Test
    void testDuplicazioneCostruttore4() {
        Giocatore autoreAtteso = new Giocatore("Player_1", 'X');
        Duplicazione duplicazione = new Duplicazione(null, null, null, autoreAtteso);
        assertEquals(autoreAtteso, duplicazione.getAutore(), "L'autore dovrebbe essere 'Player_1' con pedina 'X'");
    }

    @Test
    void testFaiMossaValidInizio() {
        Coordinate inizio = new Coordinate(0, 0);
        Coordinate fine = new Coordinate(1, 1);
        Duplicazione mossa = new Duplicazione(inizio, fine, "00:01", giocatore);

        mossa.faiMossa(tavolo);

        assertEquals(Giocatore.P_NERA, tavolo.getCasella(inizio),
        "La casella iniziale dovrebbe essere occupata dal giocatore nero");
    }

    @Test
    void testFaiMossaValidFine() {
        Coordinate inizio = new Coordinate(0, 0);
        Coordinate fine = new Coordinate(1, 1);
        Duplicazione mossa = new Duplicazione(inizio, fine, "00:01", giocatore);

        mossa.faiMossa(tavolo);

        assertEquals(Giocatore.P_NERA, tavolo.getCasella(fine),
        "La casella finale dovrebbe essere occupata dal giocatore nero");
    }

    @Test
    void testFaiMossaInvalid() {
        Coordinate inizio = new Coordinate(0, 0);
        Coordinate fine = new Coordinate(1, 1);
        Duplicazione mossa = new Duplicazione(inizio, fine, "00:01", giocatore);

        tavolo.posiziona(fine, Giocatore.P_BIANCA);

        assertThrows(RuntimeException.class, () -> {
            mossa.faiMossa(tavolo);
        }, "Dovrebbe lanciare un'eccezione se la mossa non è valida");
    }
}
