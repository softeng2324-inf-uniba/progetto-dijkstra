package it.uniba.application_package;

public class Duplicazione implements Mossa{
    
    @Override
    public void fareMossa(Tavoliere tavolo, Tavoliere.Coordinate coordIniziali, Tavoliere.Coordinate coordFinali, Giocatore giocatore) {
        if (tavolo.duplicaPedina(coordIniziali, coordFinali, giocatore.getPedina(), giocatore)) {
            System.out.println("Mossa di duplicazione eseguita con successo.");
        } else {
            System.out.println("Mossa di duplicazione fallita.");
        }
    }
}
