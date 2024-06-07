package it.uniba.application_package.GameCore;


/**
 * << Entity >>
 * Classe che gestisce i parametri del giocatore.
 */
public class Giocatore {
    private String nome;
    private char pedina;
    private int numeroPedine;
    /**
     * Rappresenta il simbolo della pedina bianca nel gioco.
     */
    public static final char P_BIANCA = '●';
    /**
     * Rappresenta il simbolo della pedina bianca nel gioco.
     */
    public static final char P_NERA = '○';

    /**
     * Inizializza i giocatori.
     *
     * @return un array di oggetti Giocatore
     */
    public static Giocatore[] getPlayers() {
        Giocatore[] players = new Giocatore[2];
        players[0] = new Giocatore("Player_1", P_NERA);
        players[1] = new Giocatore("Player_2", P_BIANCA);
        return players;
    }
    /**
     * setta il numero di pedine del giocatore corrente.
     *
     *
     */
    public void setnumPedina() {
        this.numeroPedine++;
    }

    /**
     * Restituisce il numero delle pedine.
     *
     * @return il numero delle pedine del giocatore
     */
    public int getnumPedine() {
        return this.numeroPedine;
    }

    /**
     * Restituisce una pedina.
     *
     * @return il carattere che rappresenta la pedina del giocatore
     */
    public char getPedina() {
        return this.pedina;
    }

    /**
     * Verifica se la pedina appartiene a un giocatore.
     *
     * @param g      l'oggetto Giocatore da controllare
     * @param pedina il carattere della pedina da verificare
     * @return true se la pedina appartiene al giocatore, false altrimenti
     */
    public static boolean isGiocatore(final Giocatore g, final char pedina) {
        return g.pedina == pedina;
    }

    /**
     * Imposta le informazioni base per i giocatori.
     *
     * @param nomeNuovo   il nome del nuovo giocatore
     * @param pedinaNuova il carattere della nuova pedina del giocatore
     */
    public Giocatore(final String nomeNuovo, final char pedinaNuova) {
        this.nome = nomeNuovo;
        this.pedina = pedinaNuova;
        numeroPedine = 2;
    }

    /**
     * Restituisce il nome del giocatore.
     *
     * @return il nome del giocatore
     */
    public String getNome() {
        return this.nome;
    }

    /**
     * Restituisce una stringa con il nome del giocatore.
     *
     * @return una stringa che rappresenta il giocatore
     */
    public String toString() {
        return nome;
    }

    /**
     * Esegue una mossa sul tavoliere.
     *
     * @param tavolo        il tavoliere su cui eseguire la mossa.
     * @param tipoMossa     il tipo di mossa da eseguire.
     * @param coordIniziali Le coordinate iniziali della pedina.
     * @param coordFinali   Le coordinate finali della pedina.
     * @return true se la mossa è stata eseguita con successo, false altrimenti.
     */

    public boolean eseguiMossa(final Tavoliere tavolo, final TipoMossa tipoMossa,
            final Tavoliere.Coordinate coordIniziali, final Tavoliere.Coordinate coordFinali,
            final Giocatore giocatore) {
        switch (tipoMossa) {
            case DUPLICAZIONE:
                return tavolo.duplicaPedina(coordIniziali, coordFinali, this.pedina, giocatore);
            case SALTO:
                // aggiungere caso salto
            default:
                return false;
        }
    }
}
