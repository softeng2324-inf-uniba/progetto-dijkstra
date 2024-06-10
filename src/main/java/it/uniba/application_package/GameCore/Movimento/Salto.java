package it.uniba.application_package.GameCore.Movimento;

import it.uniba.application_package.GameCore.Coordinate;
import it.uniba.application_package.GameCore.Giocatore;
import it.uniba.application_package.GameCore.Tavoliere;
/**
 * << Entity >>
 * classe salto che estende l'interfaccia mossa.
 */
public class Salto extends Mossa {

    /**
     * Costruttore di una mossa di salto.
     *
     * @param inizioMossa Le coordinate iniziali della pedina.
     * @param fineMossa   Le coordinate finali della pedina.
     * @param tempoGioco  Il tipo di pedina da saltare.
     * @param autore      Il giocatore che esegue la mossa.
     */
    public Salto(final Coordinate inizioMossa,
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
     * Questa funzione sposta la pedina di un giocatore dalla posizione iniziale alla posizione finale
    * sul tavoliere se la mossa è valida. Una mossa è considerata valida se la casella iniziale contiene
    * la pedina del giocatore e la casella finale è vuota.
    *
    * @param tavolo Il tavoliere di gioco su cui eseguire la mossa.
     * @throws RuntimeException se la mossa non è valida, ovvero se la casella iniziale non contiene la pedina
    *                          del giocatore o se la casella finale non è vuota.
    */
    @Override
    public final void faiMossa(final Tavoliere tavolo) throws RuntimeException {
        Giocatore autore = this.getAutore();
        Coordinate coordIniziali = this.getInizioMossa();
        Coordinate coordFinali = this.getFineMossa();
        if (autore.getPedina() == tavolo.getCasella(coordIniziali) && tavolo.getCasella(coordFinali) == ' ') {
            tavolo.posiziona(coordIniziali, ' ');
            tavolo.posiziona(coordFinali, autore.getPedina());
        } else {
            throw new RuntimeException("Mossa non valida");
        }
    }
    /**
     * Restituisce una rappresentazione testuale della mossa di salto.
     * @return una stringa che descrive la mossa di salto.
     */
    @Override
    public String toString() {
        String s = "SALTO da ";
        s += this.getInizioMossa().toString();
        s += " a ";
        s += this.getFineMossa().toString();
        s += " fatto da ";
        s += this.getAutore().getNome();
        s += " (" + this.getTempoGioco() + " )";
        return s;
    }
}
