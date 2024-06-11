package it.uniba.app;

import static org.junit.jupiter.api.Assertions.*;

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
    void testFaiMossaValid() {
        Coordinate inizio = new Coordinate(0, 0);
        Coordinate fine = new Coordinate(2, 2);
        Salto mossa = new Salto(inizio, fine, "00:01", giocatore);

        mossa.faiMossa(tavolo);

        assertEquals(Giocatore.P_NERA, tavolo.getCasella(fine));
        assertEquals(' ', tavolo.getCasella(inizio));
    }

    @Test
    void testFaiMossaInvalid() {
        Coordinate inizio = new Coordinate(0, 0);
        Coordinate fine = new Coordinate(2, 2);
        Salto mossa = new Salto(inizio, fine, "00:01", giocatore);

        tavolo.posiziona(fine, Giocatore.P_BIANCA);

        assertThrows(RuntimeException.class, () -> {
            mossa.faiMossa(tavolo);
        });
    }
}
