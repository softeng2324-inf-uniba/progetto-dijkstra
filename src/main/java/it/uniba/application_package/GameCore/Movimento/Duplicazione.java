package it.uniba.application_package.GameCore.Movimento;

import it.uniba.application_package.GameCore.Coordinate;
import it.uniba.application_package.GameCore.Giocatore;
import it.uniba.application_package.GameCore.Tavoliere;
/**
 * << Entity >>
 *classe esegue la mossa duplicazione e estende la classe mossa.
 */
public class Duplicazione extends Mossa {

    /**
     * Costruttore di una mossa di duplicazione.
     *
     * @param inizioMossa Le coordinate iniziali della pedina.
     * @param fineMossa   Le coordinate finali della pedina.
     * @param tempoGioco  Il tipo di pedina da saltare.
     * @param autore      Il giocatore che esegue la mossa.
     */
    public Duplicazione(final Coordinate inizioMossa,
                final Coordinate fineMossa,
                final String tempoGioco,
                final Giocatore autore) {
        this.setInizioMossa(inizioMossa);
        this.setFineMossa(fineMossa);
        this.setTempoGioco(tempoGioco);
        this.setAutore(autore);
    }
    /**
    * Esegue una mossa su un tavoliere di gioco.
    *
    * Questo metodo è finale e non può essere sovrascritto. Sposta la pedina di un giocatore dalla posizione
    * iniziale alla posizione finale sul tavoliere se la mossa è valida. Una mossa è considerata valida se
    * la casella iniziale contiene la pedina del giocatore e la casella finale è vuota. Se la mossa è valida,
     * la pedina viene spostata e il conteggio delle pedine del giocatore viene aumentato.
     *
    * @param tavolo Il tavoliere di gioco su cui eseguire la mossa.
    * @throws RuntimeException se la mossa non è valida, ovvero se la casella iniziale non contiene la pedina
    *                          del giocatore o se la casella finale non è vuota.
    */
    @Override
    public void faiMossa(final Tavoliere tavolo) throws RuntimeException {
        Giocatore autore = this.getAutore();
        Coordinate coordIniziali = this.getInizioMossa();
        Coordinate coordFinali = this.getFineMossa();

        if (autore.getPedina() == tavolo.getCasella(coordIniziali) && tavolo.getCasella(coordFinali) == ' ') {
            tavolo.posiziona(coordFinali, autore.getPedina());
            autore.aumentaPedine();
        } else {
            throw new RuntimeException("Mossa non valida");
        }
    }
    /**
     * Restituisce una rappresentazione testuale della mossa di duplicazione.
     * @return una stringa che descrive la mossa di duplicazione.
     */
    @Override
    public String toString() {
        String s = "DUPLICAZIONE da ";
        s += this.getInizioMossa().toString();
        s += " a ";
        s += this.getFineMossa().toString();
        s += " fatto da ";
        s += this.getAutore().getNome();
        s += " (" + this.getTempoGioco() + " )";
        return s;
    }
}
