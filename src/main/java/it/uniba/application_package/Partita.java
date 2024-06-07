package it.uniba.application_package.GameCore;

import it.uniba.application_package.utils.Tempo;
import it.uniba.application_package.GameCore.Movimento.Salto;
import it.uniba.application_package.GameCore.Movimento.Mossa;
import it.uniba.application_package.GameCore.Movimento.Duplicazione;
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
     * Ritorna la rappresentazione del tavoliere.
     *
     * @return una lista di stringhe che rappresenta il tavoliere
     */
    public List<String> tavoliere() {
        return this.tavolo.mostraTavoliere();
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
     * Ritorna lo stato finale della partita.
     *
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
     * Esegue una mossa di duplicazione sul tavoliere.
     *
     * @param coordIniziali Le coordinate iniziali della pedina.
     * @param coordFinali   Le coordinate finali della pedina.
     * @param tipoMossa     Il tipo di mossa da eseguire (DUPLICAZIONE).
     * @return true se la mossa è stata eseguita con successo, false altrimenti.
     */
    public boolean eseguiMossaDuplicazione(final Tavoliere.Coordinate coordIniziali,
            final Tavoliere.Coordinate coordFinali,
            final TipoMossa tipoMossa) {
        // Verificare che le coordinate siano valide
        if (!tavolo.sonoCoordinateValide(coordIniziali) || !tavolo.sonoCoordinateValide(coordFinali)) {
            System.out.println("Le coordinate non sono valide.");
            return false;
        }
        Giocatore giocatoreCorrente = getGiocatore(turno);
        giocatoreCorrente.setnumPedina();
        // giocatoreCorrente.numeroPedine++;
        try {
            boolean esito = giocatoreCorrente.eseguiMossa(tavolo, tipoMossa, coordIniziali,
                    coordFinali, giocatoreCorrente);
            if (esito) {
                turno = (turno + 1) % 2; // Passa al turno successivo
                return true;
            } else {
                System.out.println("La mossa non è valida o non è stata eseguita correttamente.");
                return false;
            }
        } catch (Exception e) {
            System.out.println("Errore durante l'esecuzione della mossa: " + e.getMessage());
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
        if (tavolierePieno()) {
            reportFinale = generaReportFinale();
        }
        return reportFinale;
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

}
