package it.uniba.application_package.utils;

import java.time.Instant;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * << Entity >>
 * gestisce lo scorrere del tempo.
 */
public class Tempo {
    private long orePassate;
    private long secondiPassati;
    private long minutiPassati;
    private Instant tempoIniziato;
    private Duration tempoTrascorso;
    private boolean avviato;
    /**
     * costruttore della classe tempo.
     */
    public Tempo() {
        orePassate = 0;
        minutiPassati = 0;
        secondiPassati = 0;
        avviato = true;
        tempoIniziato = Instant.now();
    }
    /**
     * calcola il tempo.
     */
    public void calcolaTempo() {
        if (avviato) {
            Instant attuale = Instant.now();
            tempoTrascorso = Duration.between(tempoIniziato, attuale);
            orePassate = tempoTrascorso.toHoursPart();
            secondiPassati = tempoTrascorso.toSecondsPart();
            minutiPassati = tempoTrascorso.toMinutesPart();
        }
    }
    /**
     * Variazione funzionale del metodo toString di Object.
     */
    public String toString() {
        String str = new String();
        calcolaTempo();
        str += "ore:" + orePassate + "minuti:" + minutiPassati + "secondi:" + secondiPassati;
        return str;
    }
    /**
     * Mostra il tempo trascorso.
     */
    public List<String> mostraTempo() {
        List<String> l = new ArrayList<>();
        l.add(toString());
        return l;

    }
}
