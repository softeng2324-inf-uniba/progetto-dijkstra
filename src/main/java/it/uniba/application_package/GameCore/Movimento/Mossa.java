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
     * Metodo astratto per effettuare un movimento generico.
     *
     * @param tavolo il tavoliere su cui effettuare la mossa.
     */
    public abstract void faiMossa(Tavoliere tavolo) throws RuntimeException;

    public abstract String toString();
    
    // Metodi di accesso per 'autore'
    public final Giocatore getAutore() {
        return autore;
    }

    public final void setAutore(final Giocatore autoreG) {
        this.autore = autoreG;
    }

    // Metodi di accesso per 'inizioMossa'
    public final Coordinate getInizioMossa() {
        return inizioMossa;
    }

    public final void setInizioMossa(final Coordinate mossaIniziale) {
        this.inizioMossa = mossaIniziale;
    }

    // Metodi di accesso per 'fineMossa'
    public final Coordinate getFineMossa() {
        return fineMossa;
    }

    public final void setFineMossa(final Coordinate mossaFine) {
        this.fineMossa = mossaFine;
    }

    // Metodi di accesso per 'tempoGioco'
    public final String getTempoGioco() {
        return tempoGioco;
    }

    public final void setTempoGioco(final String giocoTempo) {
        this.tempoGioco = giocoTempo;
    }
    
    
}
