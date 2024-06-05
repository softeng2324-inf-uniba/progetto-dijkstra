package it.uniba.application_package;

import java.util.ArrayList;
import java.util.List;

/**
 * << Entity >>.
 * Classe che gestisce la partita.
 */
public class Partita {
    private Tempo timer;
    private int turno;
    private boolean finita;
    private int indexVincitore;
    private int indexPerdente;
    private Giocatore[] giocatori;
    private Tavoliere tavolo;
    /**
     * Inizializza una nuova partita.
     * @return un oggetto Partita con i giocatori e il tavoliere inizializzati
     */
    public static Partita gioca() {
        Partita p = new Partita();
        p.timer = new Tempo();
        p.giocatori[0] = new Giocatore("P1", Giocatore.P_NERA);
        p.giocatori[1] = new Giocatore("P2", Giocatore.P_BIANCA);
        // mostrare il tavoliere vuoto con le pedine in posizione iniziale, non è
        // vuoto(),non è tavoliere()
        return p;
    }
    /**
     * Mostra il tempo trascorso dall'inizio della partita.
     * @return
     */
    public List<String> mostraTempo() {
        List<String> l = new ArrayList<>();
        l = this.timer.mostraTempo();
        return l;

    }
    /**
     * Ritorna il giocatore con un determinato indice.
     * @param indice l'indice del giocatore da restituire
     * @return il giocatore corrispondente all'indice
     */
    public Giocatore getGiocatore(final int indice) {
        return this.giocatori[indice];
    }
    /**
     * Ritorna l'indice del vincitore.
     * @return l'indice del vincitore
     */
    public int getIndexVincitore() {
        return this.indexVincitore;
    }
    /**
     * Ritorna l'indice del perdente.
     * @return l'indice del perdente
     */
    public int getIndexPerdente() {
        return this.indexPerdente;
    }
    /**
     * Costruttore per inizializzare una partita.
     */
    public Partita() {
        turno = 0; // turno della pedina nera,1 altrimenti
        finita = false;
        giocatori = new Giocatore[2];
        tavolo = new Tavoliere();
    }
    /**
     * Decreta il vincitore in base a quale giocatore decide di abbandonare.
     * @return una lista di stringhe con il messaggio di vincita
     */
    public List<String> abbandona() {
        List<String> output = new ArrayList<>();
        if (turno == 1) {
            this.indexVincitore = 0;
            this.indexPerdente = 1;
        } else {
            this.indexVincitore = 1;
            this.indexPerdente = 0;
        }

        output.add("ha vinto " + giocatori[indexVincitore].getNome() + " con numero pedine "
                + giocatori[indexPerdente].getnumPedine() + " a zero");
        finita = true;
        return output;
    }
    /**
     * Determina quali mosse un giocatore può fare con una determinata pedina.
     * @return una lista di stringhe con le mosse possibili
     */
    public List<String> qualiMosse() {
        Giocatore g = getGiocatore(turno);
        List<String> output = tavolo.qualiMosse(g.getPedina());
        return output;
    }
    /**
     * Ritorna la rappresentazione del tavoliere.
     * @return una lista di stringhe che rappresenta il tavoliere
     */
    public List<String> tavoliere() {
        return this.tavolo.mostraTavoliere();
    }
    /**
     * Verifica se la partita è finita.
     * @return true se la partita è finita, false altrimenti
     */
    private boolean isFinita() {
        return this.finita;
    }
    /**
     * Ritorna il numero di pedine di un giocatore.
     * @param g il giocatore di cui contare le pedine
     * @return il numero di pedine del giocatore
     */
    private int getNumPedineGiocatore(final Giocatore g) {
        return g.getnumPedine(); // Assumendo che getnumPedine sia implementato in Giocatore
    }

    /**
     * Determina il vincitore della partita.
     * @return l'indice del vincitore
     * @throws Exception se c'è un pareggio
     */
    private int getVincitore() throws Exception {
        int iVincitore;

        int pedineG1 = getNumPedineGiocatore(this.giocatori[0]);
        int pedineG2 = getNumPedineGiocatore(this.giocatori[1]);

        if (pedineG1 > pedineG2) {
            iVincitore = 0;
        } else if (pedineG1 < pedineG2) {
            iVincitore = 1;
        } else {
            throw new Exception("pareggio");
            // da implementare pareggio exception;
        }
        this.indexVincitore = iVincitore;
        return iVincitore;
    }

    /**
     * Ritorna lo stato finale della partita.
     * @return una stringa con il report dello stato finale
     */
    public String getStatusFinale() {
        String report;
        if (isFinita()) {
            try {
                int v = getVincitore();
                String nome = giocatori[v].getNome();
                report = "Il giocatore " + nome + " ha vinto";
            } catch (Exception e) {
                report = "La partita è finita in pareggio";
            }
        } else {
            report = "La partita non è ancora finita";
        }
        return report;
    }

/**
 * Esegue una mossa sul tavoliere.
 * @param movimento L'oggetto Movimento che descrive la mossa.
 * @return true se la mossa è stata eseguita con successo, false altrimenti.
 */
public boolean eseguiMossa(final Movimento movimento) {
    Tavoliere.Coordinate coordIniziali = movimento.getCoordIniziali();
    Tavoliere.Coordinate coordFinali = movimento.getCoordFinali();
    TipoMossa tipoMossa = movimento.getTipoMossa();
    
    // Verificare che le coordinate siano valide
    if (!tavolo.sonoCoordinateValide(coordIniziali) || !tavolo.sonoCoordinateValide(coordFinali)) {
        System.out.println("Le coordinate non sono valide.");
        return false;
    }

    Giocatore giocatoreCorrente = getGiocatore(turno);
    boolean esito = false;

    switch (tipoMossa) {
        case DUPLICAZIONE:
            esito = tavolo.duplicaPedina(coordIniziali, coordFinali, giocatoreCorrente.getPedina(), giocatoreCorrente);
            break;
        case SALTO:
            esito = tavolo.saltiPedina(coordIniziali, coordFinali, giocatoreCorrente.getPedina(), giocatoreCorrente);
            break;
        default:
            System.out.println("Tipo di mossa non riconosciuto.");
            return false;
    }

    if (esito) {
        turno = (turno + 1) % 2; // Passa al turno successivo
        return true;
    } else {
        System.out.println("La mossa non è valida o non è stata eseguita correttamente.");
        return false;
    }
}
}
