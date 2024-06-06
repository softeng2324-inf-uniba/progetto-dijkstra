package it.uniba.application_package;

public class Salto implements Mossa{
    
    @Override
    public void fareMossa(Tavoliere tavolo, Tavoliere.Coordinate coordIniziali, Tavoliere.Coordinate coordFinali, Giocatore giocatore) {
        if (tavolo.saltiPedina(coordIniziali, coordFinali, giocatore.getPedina(), giocatore)) {
            System.out.println("Mossa di salto eseguita con successo.");
        } else {
            System.out.println("Mossa di salto fallita.");
        }
    }
}
