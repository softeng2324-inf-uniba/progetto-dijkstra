package it.uniba.app.Entity;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import it.uniba.application_package.Entity.Tempo;

class TempoTest {

    @Test
    void testCalcolaTempoContainsOre() {
        Tempo tempo = new Tempo();
        tempo.calcolaTempo();
        assertTrue(tempo.toString().contains("ore:"), "The string should contain 'ore:'");
    }

    @Test
    void testCalcolaTempoContainsMinuti() {
        Tempo tempo = new Tempo();
        tempo.calcolaTempo();
        assertTrue(tempo.toString().contains("minuti:"), "The string should contain 'minuti:'");
    }

    @Test
    void testCalcolaTempoContainsSecondi() {
        Tempo tempo = new Tempo();
        tempo.calcolaTempo();
        assertTrue(tempo.toString().contains("secondi:"), "The string should contain 'secondi:'");
    }

    @Test
    void testMostraTempoSize() {
        Tempo tempo = new Tempo();
        List<String> tempoList = tempo.mostraTempo();
        assertEquals(1, tempoList.size(), "The list size should be 1");
    }

    @Test
    void testMostraTempoContainsOre() {
        Tempo tempo = new Tempo();
        List<String> tempoList = tempo.mostraTempo();
        assertTrue(tempoList.get(0).contains("ore:"), "The string should contain 'ore:'");
    }

    @Test
    void testMostraTempoContainsMinuti() {
        Tempo tempo = new Tempo();
        List<String> tempoList = tempo.mostraTempo();
        assertTrue(tempoList.get(0).contains("minuti:"), "The string should contain 'minuti:'");
    }

    @Test
    void testMostraTempoContainsSecondi() {
        Tempo tempo = new Tempo();
        List<String> tempoList = tempo.mostraTempo();
        assertTrue(tempoList.get(0).contains("secondi:"), "The string should contain 'secondi:'");
    }
}
