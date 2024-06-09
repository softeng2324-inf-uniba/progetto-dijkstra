package it.uniba.application_package.GameCore;

import java.util.ArrayList;
import java.util.List;

import it.uniba.application_package.GameCore.Movimento.Duplicazione;
import it.uniba.application_package.GameCore.Movimento.Mossa;
import it.uniba.application_package.GameCore.Movimento.Salto;
import it.uniba.application_package.utils.Tempo;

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
    private List<Mossa> storico;

    /**
     * Inizializza una nuova partita.
     *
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
     *
     * @return
     */
    public List<String> mostraTempo() {
        return this.timer.mostraTempo();
    }
    /**
     * Ritorna il giocatore con un determinato indice.
     *
     * @param indice l'indice del giocatore da restituire
     * @return il giocatore corrispondente all'indice
     */
    public Giocatore getGiocatore(final int indice) {
        return this.giocatori[indice];
    }
    /**
     * Ritorna l'indice del vincitore.
     *
     * @return l'indice del vincitore
     */
    public int getIndexVincitore() {
        return this.indexVincitore;
    }
    /**
     * Ritorna l'indice del perdente.
     *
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
        storico = new ArrayList<Mossa>();
    }
    /**
     * Decreta il vincitore in base a quale giocatore decide di abbandonare.
     *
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

        output.add("Ha vinto " + giocatori[indexVincitore].getNome() + " con numero di pedine "
                + giocatori[indexVincitore].getnumPedine() + " a 0");
        finita = true;
        return output;
    }
    /**
     * Determina quali mosse un giocatore può fare con una determinata pedina.
     *
     * @return una lista di stringhe con le mosse possibili
     */
    public List<String> qualiMosse() {
        Giocatore g = getGiocatore(turno);
        List<String> output = tavolo.qualiMosse(g.getPedina());
        return output;
    }
    /**
 * Controlla se ci sono mosse disponibili per il giocatore corrente.
 * Questo metodo esamina il tabellone di gioco generato dal metodo {@code qualiMosse}
 * per verificare se ci sono mosse disponibili indicate dai codici colore.
 * Se non ci sono mosse disponibili, il turno viene cambiato al prossimo giocatore.
 * @return {@code true} se non ci sono mosse disponibili e il turno viene cambiato,
 *         {@code false} se ci sono mosse disponibili per il giocatore corrente.
 */
public final boolean mosseDisponibili() {
    List<String> tab = qualiMosse();
    boolean moveFound = false;
    for (String line : tab) {
        if (line.contains(Tavoliere.ANSI_RED)
        || line.contains(Tavoliere.ANSI_YELLOW)
        || line.contains(Tavoliere.ANSI_PURPLE)) {
            moveFound = true;
            break;
        }
    }
    if (!moveFound) {
        turno = (turno + 1) % 2;
        return true;
    } else {
        return false;
    }
}
    /**
     * Ritorna la rappresentazione del tavoliere.
     *
     * @return una lista di stringhe che rappresenta il tavoliere
     */
    public List<String> tavoliere() {
        List<String> output = new ArrayList<String>();
        if (turno == 0) {
            output.add(" Tocca al nero (" + Giocatore.P_NERA + ").\n");
        } else {
            output.add(" Tocca al bianco (" + Giocatore.P_BIANCA + ").\n");
        }
        output.addAll(this.tavolo.mostraTavoliere());
        return output;
    }
    /**
     * Verifica se la partita è finita.
     *
     * @return true se la partita è finita, false altrimenti
     */
    private boolean isFinita() {
        return this.finita;
    }
    /**
     * Ritorna il numero di pedine di un giocatore.
     *
     * @param g il giocatore di cui contare le pedine
     * @return il numero di pedine del giocatore
     */
    private int getNumPedineGiocatore(final Giocatore g) {
        return g.getnumPedine(); // Assumendo che getnumPedine sia implementato in Giocatore
    }
    /**
     * Determina il vincitore della partita.
     *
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
     * Esegue una mossa sul tavoliere.
     * @param coordIniziali Le coordinate iniziali della pedina.
     * @param coordFinali   Le coordinate finali della pedina.
     */
    public void eseguiMossa(final Coordinate coordIniziali, final Coordinate coordFinali)
            throws IllegalArgumentException, IllegalAccessError {
        int distance = (int) Coordinate.calcolaDistanza(coordIniziali, coordFinali);
        Giocatore g = getGiocatore(turno);
        Mossa m;
        switch (distance) {
            case 1:
                m = new Duplicazione(coordIniziali, coordFinali, timer.toString(), g);
                break;

            case 2:
                m = new Salto(coordIniziali, coordFinali, timer.toString(), g);
                break;

            default:
                throw new IllegalArgumentException("Coordinate non valide");
        }

        try {
            m.faiMossa(tavolo);
            storico.add(m);
            contagio(tavolo, coordFinali, g);
            turno = (turno + 1) % 2;
        } catch (RuntimeException e) {
            throw new IllegalAccessError("Mossa non valida");
        }

    }
    /**
     * Metodo che si occuppa della cattura delle pedine.
     * @param tavolo2
     * @param coordFinali
     * @param g
     */
    public void contagio(final Tavoliere tavolo2, final Coordinate coordFinali, final Giocatore g) {
        // mi posiziono all'angolo sup sinistro
        int y = coordFinali.getY() - 1; // riga
        int x = coordFinali.getX() - 1; // colonna
        int rigaCorrente = y;
        int colonnaCorrente = x;
        final int lato = 3;
        // disegno il lato superiore
        for (int counter = 1; counter < lato; counter++) {
            if (isCatturabile(tavolo2, rigaCorrente, colonnaCorrente, g)) {
                cattura(tavolo2, rigaCorrente, colonnaCorrente, g);
            }
            colonnaCorrente++;
        }
        // mi muovo verso il basso
        for (int counter = 1; counter < lato; counter++) {
            if (isCatturabile(tavolo2, rigaCorrente, colonnaCorrente, g)) {
                cattura(tavolo2, rigaCorrente, colonnaCorrente, g);
            }
            rigaCorrente++;
        }
        // mi muovo verso sinistra
        for (int counter = 1; counter < lato; counter++) {
            if (isCatturabile(tavolo2, rigaCorrente, colonnaCorrente, g)) {
                cattura(tavolo2, rigaCorrente, colonnaCorrente, g);
            }
            colonnaCorrente--;
        }
        // vado verso su
        for (int counter = 1; counter < lato; counter++) {
            if (isCatturabile(tavolo2, rigaCorrente, colonnaCorrente, g)) {
                cattura(tavolo2, rigaCorrente, colonnaCorrente, g);
            }
            rigaCorrente--;
        }

    }
    /**
     * Metodo che si occupa di mangiare una pedina.
     * @param tavolo2
     * @param rigaCorrente
     * @param colonnaCorrente
     * @param g
     */
    private void cattura(final Tavoliere tavolo2, final int rigaCorrente, final int colonnaCorrente,
     final Giocatore g) {
        Coordinate coordinataCorrente = new Coordinate(rigaCorrente, colonnaCorrente);
        tavolo2.posiziona(coordinataCorrente, g.getPedina());
        g.aumentaPedine();
        cercaVittima(g).decrementaPedine();

    }
    /**
     * Cerca il giocatore le cui pedine sono state mangiate.
     * @param g giocatore che mangia le pedine.
     * @return vittima
     */
    private Giocatore cercaVittima(final Giocatore g) {
        int t = 0;
        for (int i = 0; i < giocatori.length; i++) {
            if (g != giocatori[i]) {
                t = i;
                break;
            }
        }
        return giocatori[t];
    }
    /**
     * Verifica se è presenta una casella di colore diverso e quindi che può essere mangiata.
     * @param tavolo2
     * @param rigaCorrente
     * @param colonnaCorrente
     * @param g
     * @return
     */
    private boolean isCatturabile(final Tavoliere tavolo2, final int rigaCorrente, final int colonnaCorrente,
    final Giocatore g) {

        try {
            Coordinate coordinataCorrente = new Coordinate(rigaCorrente, colonnaCorrente);
            return tavolo2.getCasella(coordinataCorrente) != g.getPedina()
             && tavolo2.getCasella(coordinataCorrente) != ' ';
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Verifica se il tavoliere è completamente riempito.
     *
     * @return true se il tavoliere è pieno, false altrimenti
     */
    public boolean tavolierePieno() {
        for (int riga = 0; riga < tavolo.getMAXRIGHE(); riga++) {
            for (int colonna = 0; colonna < tavolo.getMAXCOLONNE(); colonna++) {
                if (tavolo.getPosizione(riga, colonna) == ' ') {
                    return false; // Se c'è almeno una casella vuota, il tavoliere non è pieno
                }
            }
        }
        return true;
    }

    /**
     * Determina il vincitore della partita se il tavoliere è pieno.
     *
     * @return una stringa con il report dello stato finale
     */
    public List<String> finePartitaSeTavolierePieno() {
        List<String> reportFinale = new ArrayList<>();
        if (tavolierePieno() || pedineFinite(this.giocatori)) {
            reportFinale = generaReportFinale();
        }
        return reportFinale;
    }
    /**
     * Stabilisce se uno dei player ha finito le pedine.
     * @param giocatori2
     * @return
     */
    private boolean pedineFinite(final Giocatore[] giocatori2) {
        boolean esito = false;
        for (Giocatore g: giocatori2) {
            if (g.getnumPedine() == 0) {
                esito = true;
                return esito;
            }
        }
        return esito;
    }
    /**
     * Genera il report finale quando il tavoliere è pieno e determina il vincitore.
     *
     * @return una stringa con il report dello stato finale.
     */
    public final List<String> generaReportFinale() {
        String vincitore;
        if (giocatori[0].getnumPedine() > giocatori[1].getnumPedine()) {
            vincitore = "Nero";
        } else if (giocatori[0].getnumPedine() < giocatori[1].getnumPedine()) {
            vincitore = "Bianco";
        } else {
            vincitore = "Pareggio";
        }
        List<String> report = new ArrayList<>();
        if (giocatori[1].getnumPedine() == giocatori[0].getnumPedine()) {
            report.add("La partita è finita in " + vincitore);
        } else {
            report.add("Il vincitore è " + vincitore);
        }
        report.add("Punti Nero: " + giocatori[0].getnumPedine());
        report.add("Punti Bianco: " + giocatori[1].getnumPedine());
        return report;
    }
    /**
     * Restituisce lo storico delle mosse effettuate.
     * @return una lista di stringhe con le mosse effettuate
     */
    public List<String> getStorico() {
        List<String> output = new ArrayList<>();
        for (Mossa mossa : storico) {
            output.add(mossa.toString());
        }
        return output;
    }
}
