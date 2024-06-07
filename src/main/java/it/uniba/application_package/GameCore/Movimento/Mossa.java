package it.uniba.application_package.GameCore.Movimento;

import it.uniba.application_package.GameCore.Coordinate;
import it.uniba.application_package.GameCore.Giocatore;
import it.uniba.application_package.GameCore.Tavoliere;

/**
 * Classe Astratta Mossa.
 */
public abstract class Mossa {
    private Giocatore autore;
    private Coordinate inizioMossa;
    private Coordinate fineMossa;
    private String tempoGioco;
    
    
    /**
     *Metodo astratto per effettuare un movimento generico.
     *@param tavolo il tavoliere su cui effettuare la mossa.
     */
    public abstract void faiMossa(Tavoliere tavolo) throws RuntimeException;
    
    // Metodi di accesso per 'autore'
    public Giocatore getAutore() {
        return autore;
    }

    public void setAutore(Giocatore autore) {
        this.autore = autore;
    }

    // Metodi di accesso per 'inizioMossa'
    public Coordinate getInizioMossa() {
        return inizioMossa;
    }

    public void setInizioMossa(Coordinate inizioMossa) {
        this.inizioMossa = inizioMossa;
    }

    // Metodi di accesso per 'fineMossa'
    public Coordinate getFineMossa() {
        return fineMossa;
    }

    public void setFineMossa(Coordinate fineMossa) {
        this.fineMossa = fineMossa;
    }

    // Metodi di accesso per 'tempoGioco'
    public String getTempoGioco() {
        return tempoGioco;
    }

    public void setTempoGioco(String tempoGioco) {
        this.tempoGioco = tempoGioco;
    }
}

