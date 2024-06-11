package it.uniba.application_package.Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * << Entity >>
 * Classe per rappresentare il tavoliere del gioco.
 */
public class Tavoliere {
    /**
     * Costante per il reset del colore ANSI.
     */
    public static final String ANSI_RESET = "\u001B[0m";
    /**
     * Costante per il colore rosso ANSI.
     */
    public static final String ANSI_RED = "\u001B[41m";
    /**
     * Costante per il colore giallo ANSI.
     */
    public static final String ANSI_YELLOW = "\u001B[43m";
    /**
     * Costante per il colore viola ANSI.
     */
    public static final String ANSI_PURPLE = "\u001B[45m";

    public static final int MAXBLOCCABILI = 9;
    public static final int MAX_RIGHE = 7;
    public static final int MAX_COLONNE = 7;

    static final char[][] MATRIX = {
            {' ', ' ', ' ', ' ', 'A', ' ', ' ', ' ', 'B', ' ', ' ', ' ', 'C', ' ', ' ', ' ', 'D', ' ', ' ', ' ', 'E',
                    ' ', ' ', ' ', 'F', ' ', ' ', ' ', 'G', ' ', ' ' },
            {' ', ' ', '╔', '═', '═', '═', '╦', '═', '═', '═', '╦', '═', '═', '═', '╦', '═', '═', '═', '╦', '═', '═',
                    '═', '╦', '═', '═', '═', '╦', '═', '═', '═', '╗', ' ', ' ' },
            {'1', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#',
                    ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '1' },
            {' ', ' ', '╠', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═',
                    '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╣', ' ', ' ' },
            {'2', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#',
                    ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '2' },
            {' ', ' ', '╠', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═',
                    '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╣', ' ', ' ' },
            {'3', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#',
                    ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '3' },
            {' ', ' ', '╠', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═',
                    '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╣', ' ', ' ' },
            {'4', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#',
                    ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '4' },
            {' ', ' ', '╠', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═',
                    '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╣', ' ', ' ' },
            {'5', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#',
                    ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '5' },
            {' ', ' ', '╠', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═',
                    '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╣', ' ', ' ' },
            {'6', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#',
                    ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '6' },
            {' ', ' ', '╠', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═',
                    '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╣', ' ', ' ' },
            {'7', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#',
                    ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '7' },
            {' ', ' ', '╚', '═', '═', '═', '╩', '═', '═', '═', '╩', '═', '═', '═', '╩', '═', '═', '═', '╩', '═', '═',
                    '═', '╩', '═', '═', '═', '╩', '═', '═', '═', '╝', ' ', ' ' },
            {' ', ' ', ' ', ' ', 'A', ' ', ' ', ' ', 'B', ' ', ' ', ' ', 'C', ' ', ' ', ' ', 'D', ' ', ' ', ' ', 'E',
                    ' ', ' ', ' ', 'F', ' ', ' ', ' ', 'G', ' ', ' ' },
    };

    private char[][] tavolo = new char[MAX_RIGHE][MAX_COLONNE];

    /**
     * Costruttore per inizializzare il tavoliere.
     * @param toblock lista di coordinate da considerare bloccate
     */
    public Tavoliere(final List<Coordinate> toblock) {
        for (int i = 0; i < MAX_RIGHE; i++) {
            for (int j = 0; j < MAX_COLONNE; j++) {
                Coordinate actual = new Coordinate(i, j);
                if (toblock.contains(actual)) {
                    this.tavolo[i][j] = 'X';
                } else {
                    this.tavolo[i][j] = ' ';
                }
            }
        }
        preparaPerIniziare();
    }

    /**
     * ritorna il numero massimo di righe.
     *
     * @return ritorna max righe
     */
    public int getMAXRIGHE() {
        return MAX_RIGHE;
    }

    /**
     * ritorna il numero massimo di colonne.
     *
     * @return ritorna max colonne.
     */
    public int getMAXCOLONNE() {
        return MAX_COLONNE;
    }

    /**
     * Metodo per preparare il tavoliere iniziale, posizionando le pedine ai lati
     * del tavoliere.
     */
    private void preparaPerIniziare() {
        this.tavolo[0][0] = Giocatore.P_NERA;
        this.tavolo[MAX_RIGHE - 1][MAX_COLONNE - 1] = Giocatore.P_NERA;
        this.tavolo[0][MAX_COLONNE - 1] = Giocatore.P_BIANCA;
        this.tavolo[MAX_RIGHE - 1][0] = Giocatore.P_BIANCA;
    }

    /**
     * Metodo per leggere una certa posizione sul tavoliere.
     *
     * @param c Coppia di coordinate(x,y) in cui cercare.
     * @return ciò che sta in quella posizione sul tavoliere.
     */
    public char getCasella(final Coordinate c) {
        return tavolo[c.getY()][c.getX()];
    }

    /**
     * ritorna una posizione del tavoliere in base alle righe e colonne.
     *
     * @param riga
     * @param colonna
     * @return una posizione del tavoliere.
     */
    public char getPosizione(final int riga, final int colonna) {
        return tavolo[riga][colonna];
    }

    /**
     * Metodo per posizionare una pedina in una certa posizione sul tavoliere.
     *
     * @param c      Coppia di coordinate(x,y) in cui posizionare la pedina.
     * @param pedina Il tipo di pedina da posizionare.
     */
    public void posiziona(final Coordinate c, final char pedina) {
        tavolo[c.getY()][c.getX()] = pedina;
    }

    /**
     * Metodo per ottenere una rappresentazione vuota del tavoliere.
     *
     * @return Una lista di stringhe rappresentanti il tavoliere vuoto.
     */
    public static List<String> vuoto() {
        List<String> tabella = new ArrayList<>();
        for (char[] riga : MATRIX) {
            StringBuilder line = new StringBuilder();
            for (char carattere : riga) {
                if (carattere == '#') {
                    line.append(' ');
                } else {
                    line.append(carattere);
                }
            }
            tabella.add(line.toString());

        }

        return tabella;
    }

    /**
     * Metodo per ottenere una rappresentazione del tavoliere con le posizioni
     * attuali delle pedine.
     *
     * @return Una lista di stringhe rappresentanti il tavoliere con le pedine.
     */
    public List<String> mostraTavoliere() {
        List<String> tabella = new ArrayList<>();
        int realRighe = 0;
        for (char[] riga : MATRIX) {
            String line = "";
            int colonne = 0;
            for (char carattere : riga) {
                if (carattere == '#') {
                    line += this.tavolo[realRighe][colonne];
                    colonne++;
                } else {
                    line += carattere;
                }
            }
            if (colonne == MAX_COLONNE) {
                realRighe++;
            }
            tabella.add(line);

        }
        return tabella;
    }

    /**
     * Metodo per ottenere le coordinate di tutte le pedine di un certo tipo sul
     * tavoliere.
     *
     * @param pedina Il tipo di pedina da cercare.
     * @return Una lista di oggetti Coordinate che rappresentano le posizioni delle
     *         pedine.
     */
    private List<Coordinate> getCoordAll(final char pedina) {
        List<Coordinate> coord = new ArrayList<Coordinate>();
        for (int riga = 0; riga < MAX_RIGHE; riga++) {
            for (int colonna = 0; colonna < MAX_COLONNE; colonna++) {
                if (tavolo[riga][colonna] == pedina) {
                    coord.add(new Coordinate(riga, colonna));
                }
            }
        }
        return coord;
    }

    /**
     * Metodo per ottenere le possibili mosse di una certa pedina.
     *
     * @param pedina Il tipo di pedina di cui cercare le mosse.
     * @return Una lista di stringhe rappresentanti le mosse possibili.
     */
    public List<String> qualiMosse(final char pedina) {
        List<Coordinate> cList = this.getCoordAll(pedina);
        String[][] colors = this.getColorMATRIX(cList);
        List<String> tabella = new ArrayList<>();
        int realRighe = 0;
        for (char[] riga : MATRIX) {
            String line = "";
            int colonne = 0;
            for (char carattere : riga) {
                if (carattere == '#') {
                    if (colors[realRighe][colonne] != null) {
                        line += colors[realRighe][colonne];
                    }
                    line += this.tavolo[realRighe][colonne];
                    line += Tavoliere.ANSI_RESET;
                    colonne++;
                } else {
                    line += carattere;
                }
            }
            if (colonne == MAX_COLONNE) {
                realRighe++;
            }
            tabella.add(line);
        }
        return tabella;
    }

    /**
     * Metodo per ottenere una matrice di stringhe rappresentanti i colori delle
     * caselle intorno a una pedina.
     *
     * @param cList Una lista di Coordinate rappresentanti le posizioni delle
     *              pedine.
     * @return Una matrice di stringhe rappresentanti i colori delle caselle intorno
     *         alle pedine.
     */
    private String[][] getColorMATRIX(final List<Coordinate> cList) {
        String[][] definitivaMATRIX = new String[MAX_RIGHE][MAX_COLONNE];
        for (Coordinate c : cList) {
            merge(definitivaMATRIX, disegnaQuadrato(c, 1, Tavoliere.ANSI_YELLOW));
            merge(definitivaMATRIX, disegnaQuadrato(c, 2, Tavoliere.ANSI_RED));
        }

        return definitivaMATRIX;
    }

    /**
     * Metodo per unire due matrici di stringhe.
     *
     * @param dst     La matrice di destinazione in cui unire i valori.
     * @param toMerge La matrice da unire.
     */
    private void merge(final String[][] dst, final String[][] toMerge) {
        for (int riga = 0; riga < MAX_RIGHE; riga++) {
            for (int colonna = 0; colonna < MAX_COLONNE; colonna++) {
                if (!Objects.equals(dst[riga][colonna], toMerge[riga][colonna])) {
                    if (dst[riga][colonna] == null) {
                        dst[riga][colonna] = toMerge[riga][colonna];
                    } else if (toMerge[riga][colonna] == null) {
                        continue;
                    } else {
                        dst[riga][colonna] = Tavoliere.ANSI_PURPLE;
                    }
                }
            }
        }
    }

    /**
     * Metodo per disegnare un quadrato intorno a una pedina.
     *
     * @param c        Le coordinate della pedina.
     * @param distance La distanza del quadrato dalla pedina.
     * @param colore   Il colore del quadrato.
     * @return Una matrice di stringhe rappresentante il quadrato disegnato.
     */
    public String[][] disegnaQuadrato(final Coordinate c, final int distance, final String colore) {
        String[][] lvParziale = new String[MAX_RIGHE][MAX_COLONNE];
        // mi posiziono all'angolo sup sinistro
        int rigaCorrente = c.getY() - distance;
        int colonnaCorrente = c.getX() - distance;
        int lato = distance * 2 + 1;
        // disegno il lato superiore
        for (int counter = 1; counter < lato; counter++) {
            if (possibile(rigaCorrente, colonnaCorrente)) {
                lvParziale[rigaCorrente][colonnaCorrente] = colore;
            }
            colonnaCorrente++;
        }
        // mi muovo verso il basso
        for (int counter = 1; counter < lato; counter++) {
            if (possibile(rigaCorrente, colonnaCorrente)) {
                lvParziale[rigaCorrente][colonnaCorrente] = colore;
            }
            rigaCorrente++;
        }
        // mi muovo verso sinistra
        for (int counter = 1; counter < lato; counter++) {
            if (possibile(rigaCorrente, colonnaCorrente)) {
                lvParziale[rigaCorrente][colonnaCorrente] = colore;
            }
            colonnaCorrente--;
        }
        // vado verso su
        for (int counter = 1; counter < lato; counter++) {
            if (possibile(rigaCorrente, colonnaCorrente)) {
                lvParziale[rigaCorrente][colonnaCorrente] = colore;
            }
            rigaCorrente--;
        }
        // disegno finito
        return lvParziale;
    }

    /**
     * Metodo per verificare se una certa posizione sul tavoliere è possibile.
     *
     * @param riga    La coordinata della riga.
     * @param colonna La coordinata della colonna.
     * @return True se la posizione è possibile, False altrimenti.
     */
    private boolean possibile(final int riga, final int colonna) {
        if (riga < MAX_RIGHE && riga >= 0) {
            if (colonna < MAX_COLONNE && colonna >= 0) {
                if (this.tavolo[riga][colonna] == ' ') {
                    return true;
                }
            }
        }
        return false;
    }

}
