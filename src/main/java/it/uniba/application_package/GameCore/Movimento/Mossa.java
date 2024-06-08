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

    /**
     * Restituisce una rappresentazione testuale della mossa.
     * @return una stringa rappresentante la mossa.
     */
    public abstract String toString();
    
    // Metodi di accesso per 'autore'

    /**
     * Restituisce l'autore della mossa.
     * 
     * @return l'autore della mossa.
     */
    public final Giocatore getAutore() {
        return autore;
    }

    /**
     * Imposta l'autore della mossa.
     * 
     * @param autoreG il giocatore autore della mossa.
     */
    public final void setAutore(final Giocatore autoreG) {
        this.autore = autoreG;
    }

    // Metodi di accesso per 'inizioMossa'

    /**
     * Restituisce la coordinata di inizio della mossa.
     * 
     * @return La coordinata di inizio della mossa.
     */
    public final Coordinate getInizioMossa() {
        return inizioMossa;
    }

    /**
     * Imposta la coordinata di inizio mossa.
     * 
     * @param mossaIniziale la coordinata di inizio mossa.
     */
    public final void setInizioMossa(final Coordinate mossaIniziale) {
        this.inizioMossa = mossaIniziale;
    }

    // Metodi di accesso per 'fineMossa'

    /**
     * Restituisce la coordinata di fine mossa.
     * 
     * @return la coordinata di fine mossa.
     */
    public final Coordinate getFineMossa() {
        return fineMossa;
    }

    /**
     * Imposta la coordinata di fine mossa.
     * 
     * @param mossaFine la coordinata di fine mossa.
    */
    public final void setFineMossa(final Coordinate mossaFine) {
        this.fineMossa = mossaFine;
    }

    // Metodi di accesso per 'tempoGioco'

    /**
     * Restituisce il tempo di gioco.
     * 
     * @return il tempo di gioco.
     */
    public final String getTempoGioco() {
        return tempoGioco;
    }

    /**
     * Imposta il tempo di gioco.
     * 
     * @param giocoTempo
     */
    public final void setTempoGioco(final String giocoTempo) {
        this.tempoGioco = giocoTempo;
    }
    
}
