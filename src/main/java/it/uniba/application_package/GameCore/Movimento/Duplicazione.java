package it.uniba.application_package.GameCore.Movimento;


import it.uniba.application_package.GameCore.Coordinate;
import it.uniba.application_package.GameCore.Giocatore;
import it.uniba.application_package.GameCore.Tavoliere;

public class Duplicazione extends Mossa{
    
    /**
     * Costruttore di una mossa di duplicazione.
     * @param inizioMossa Le coordinate iniziali della pedina.
     * @param fineMossa Le coordinate finali della pedina.
     * @param tempoGioco Il tipo di pedina da saltare.
     * @param autore Il giocatore che esegue la mossa.
     */
    public Duplicazione(Coordinate inizioMossa, Coordinate fineMossa, String tempoGioco, Giocatore autore){
        this.setInizioMossa(inizioMossa);
        this.setFineMossa(fineMossa);
        this.setTempoGioco(tempoGioco);
        this.setAutore(autore);
    }
    
    @Override
    public void faiMossa(Tavoliere tavolo)throws RuntimeException{
        Giocatore autore = this.getAutore();
        Coordinate coordIniziali = this.getInizioMossa();
        Coordinate coordFinali = this.getFineMossa();
        
        if(autore.getPedina() == tavolo.getCasella(coordIniziali) && tavolo.getCasella(coordFinali) == ' ') {
            tavolo.posiziona(coordFinali, autore.getPedina());
            autore.aumentaPedine();
        }else{
            throw new RuntimeException("Mossa non valida");
        }
    }
    
}
