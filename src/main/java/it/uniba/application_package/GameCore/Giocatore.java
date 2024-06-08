package it.uniba.application_package.GameCore;

import java.util.Iterator;

/**
 * << Entity >>
 * Classe che gestisce i parametri del giocatore.
 */
public class Giocatore {
    private final String nome;
    private final char pedina;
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
     * Restituisce il numero delle pedine.
     *
     * @return il numero delle pedine del giocatore
     */
    public int getnumPedine() {
        return this.numeroPedine;
    }

    /**
     * Aumenta il numero delle pedine.
     */
    public void aumentaPedine() {
        this.numeroPedine++;
    }
    /**
     * Decrementa il numero delle pedine.
     * @return
     */
    public void decrementaPedine() {
        this.numeroPedine--;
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
}
