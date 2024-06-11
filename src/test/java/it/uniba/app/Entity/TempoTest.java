package it.uniba.app.Entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.List;

import org.junit.jupiter.api.Test;

import it.uniba.application_package.Entity.Tempo;

class TempoTest {

    @Test
    void testCalcolaTempo() {
        Tempo tempo = new Tempo();
        tempo.calcolaTempo();
        assertTrue(tempo.toString().contains("ore:"));
        assertTrue(tempo.toString().contains("minuti:"));
        assertTrue(tempo.toString().contains("secondi:"));
    }

    @Test
    void testMostraTempo() {
        Tempo tempo = new Tempo();
        List<String> tempoList = tempo.mostraTempo();
        assertEquals(1, tempoList.size());
        assertTrue(tempoList.get(0).contains("ore:"));
        assertTrue(tempoList.get(0).contains("minuti:"));
        assertTrue(tempoList.get(0).contains("secondi:"));
    }
}
