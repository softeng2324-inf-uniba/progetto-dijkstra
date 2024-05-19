package it.uniba.application_package;
import java.util.ArrayList;
import java.util.List;

public class Partita {
    private int turno;
    private boolean finita;
    private int index_vincitore;
    private int index_perdente;
    private Giocatore[] giocatori;
    private Tavoliere tavolo;

    public static Partita gioca() {
        Partita p = new Partita();
        p.giocatori[0] = new Giocatore("P1", Giocatore.P_nera);
        p.giocatori[1] = new Giocatore("P2", Giocatore.P_bianca);
      
        // mostrare il tavoliere vuoto con le pedine in posizione iniziale, non è
        // vuoto(),non è tavoliere()
        return p;
    }

    public Giocatore get_giocatore(int indice) {
        return this.giocatori[indice];
    }

    public int get_index_vincitore() {
        return this.index_vincitore;
    }

    public int get_index_perdente() {
        return this.index_perdente;
    }

    // costruttori
    public Partita() {
        turno = 0;// turno della pedina nera,1 altrimenti
        finita = false;
        giocatori = new Giocatore[2];
        tavolo = new Tavoliere();
    }

    // metodi richiedi da specifica
    public void help() {
    }

    public List<String> abbandona() {
        List<String> output = new ArrayList<>();
        if (turno == 1) {
            this.index_vincitore = 0;
            this.index_perdente = 1;

        } else {
            this.index_vincitore = 1;
            this.index_perdente = 0;
        }

        output.add("ha vinto " + giocatori[index_vincitore] + " con numero pedine "
                + giocatori[index_perdente].getnumPedine() + " a zero");
        return output;
    }

    public List<String> qualiMosse() {
        Giocatore g = get_giocatore(turno);
        List<String> output = tavolo.qualiMosse(g.pedina);
        return output;
    }

    public List<String> tavoliere() {
        return this.tavolo.mostraTavoliere();
    }

    // metodi privati
    /* da implemetare
    private void set_finita() {
        this.finita = true;
    }
    */

    private boolean is_finita() {
        return this.finita;
    }

    private int get_nPedineGiocatore(Giocatore g) {
        int pedine = 0;
        // da implementare
        return pedine;
    }

    private int get_vincitore() throws Exception {
        int i_vincitore;

        int pedine_g1 = get_nPedineGiocatore(this.giocatori[0]),
                pedine_g2 = get_nPedineGiocatore(this.giocatori[1]);

        if (pedine_g1 > pedine_g2)
            i_vincitore = 0;
        else if (pedine_g1 < pedine_g2)
            i_vincitore = 1;
        else
            throw new Exception("pareggio");
        // da implementare pareggio exception;

        this.index_vincitore = i_vincitore;
        return i_vincitore;
    }

    // metodi di stampa informazioni
    public String get_status_finale(Giocatore vincitore) {
        String report = "";
        if (is_finita()) {
            try {
                int v = get_vincitore();
                String nome = giocatori[v].get_nome();
                report = "Il giocatore " + nome + " ha vinto";
            } catch (Exception e) {
                report = "La partita è finita in pareggio";
            }
        }

        return report;
    }

}