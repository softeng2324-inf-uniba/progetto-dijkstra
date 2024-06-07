package it.uniba.application_package.GameCore;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * << Entity >>
 * Classe per rappresentare il tavoliere del gioco.
 */
public class Tavoliere {
    /**
     * Classe interna per rappresentare le coordinate nel tavoliere.
     */
    public class Coordinate {
        private int x;
        private int y;

        /**
         * Costruttore per inizializzare le coordinate.
         * @param coordY La coordinata Y.
         * @param coordX La coordinata X.
         */
        public Coordinate(final int coordY, final int coordX) {
            this.x = coordX;
            this.y = coordY;
        }

    /**
     * Restituisce la coordinata X.
     * @return la coordinata X.
     */
    public int getX() {
        return x;
    }

    /**
     * Restituisce la coordinata Y.
     * @return la coordinata Y.
     */
    public int getY() {
        return y;
    }

        /**
        * Metodo per ottenere una rappresentazione testuale delle coordinate.
        * @return Le coordinate nel formato "(x, y)".
        */
        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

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

    private static final int MAX_RIGHE = 7;
    private static final int MAX_COLONNE = 7;
    /**
     * ritorna il numero massimo di righe.
     * @return ritorna max righe
     */
    public int getMAXRIGHE() {
        return MAX_RIGHE;
    }
    /**
     * ritorna il numero massimo di colonne.
     * @return ritorna max colonne.
     */
    public int getMAXCOLONNE() {
        return MAX_COLONNE;
    }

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
     */
    public Tavoliere() {

        for (int i = 0; i < MAX_RIGHE; i++) {
            for (int j = 0; j < MAX_COLONNE; j++) {
                this.tavolo[i][j] = ' ';
            }
        }
        preparaPerIniziare();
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
     * Metodo per ottenere una rappresentazione vuota del tavoliere.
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
     * @param pedina Il tipo di pedina da cercare.
     * @return Una lista di oggetti Coordinate che rappresentano le posizioni delle
     *         pedine.
     */
    public List<Coordinate> getCoordAll(final char pedina) {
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
     * Metodo per posizionare una pedina in una certa posizione sul tavoliere.
     * @param i      La coordinata della riga.
     * @param j      La coordinata della colonna.
     * @param pedina Il tipo di pedina da posizionare.
     */
    public void posiziona(final int i, final int j, final char pedina) {
    }

    /**
     * Metodo per ottenere le possibili mosse di una certa pedina.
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
     * @param c        Le coordinate della pedina.
     * @param distance La distanza del quadrato dalla pedina.
     * @param colore   Il colore del quadrato.
     * @return Una matrice di stringhe rappresentante il quadrato disegnato.
     */
    public String[][] disegnaQuadrato(final Coordinate c, final int distance, final String colore) {
        String[][] lvParziale = new String[MAX_RIGHE][MAX_COLONNE];
        // mi posiziono all'angolo sup sinistro
        int rigaCorrente = c.y - distance;
        int colonnaCorrente = c.x - distance;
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
                    /**
                     * Metodo per duplicare una pedina sul tavoliere.
                     * @param coordIniziali Le coordinate iniziali della pedina.
                     * @param coordFinali Le coordinate finali della pedina.
                     * @param pedina Il tipo di pedina da duplicare.
                     * @return True se la duplicazione è avvenuta, False altrimenti.
                     */

                    public boolean duplicaPedina(final Coordinate coordIniziali, final Coordinate coordFinali,
                    final char pedina, final Giocatore giocatore) {
                        if (isMossaValida(coordIniziali, coordFinali, 1)
                        && giocatore.getPedina() == tavolo[coordIniziali.y][coordIniziali.x]) {
                            tavolo[coordFinali.y][coordFinali.x] = pedina;
                            return true;
                        }
                        return false;
                    }

    //Aggiunta del metodo per far saltare una pedina

/**
 * Metodo per verificare se una mossa è valida.
 * @param coordIniziali Le coordinate iniziali della pedina.
 * @param coordFinali Le coordinate finali della pedina.
 * @param distanza La distanza della mossa (1 per duplicazione, 2 per salto).
 * @return true se la mossa è valida, false altrimenti.
 */
private boolean isMossaValida(final Coordinate coordIniziali, final Coordinate coordFinali, final int distanza) {
    if (!sonoCoordinateValide(coordIniziali) || !sonoCoordinateValide(coordFinali)) {
        return false;
    }

    int dx = Math.abs(coordIniziali.getX() - coordFinali.getX());
    int dy = Math.abs(coordIniziali.getY() - coordFinali.getY());

    // La mossa è valida se è all'interno della distanza consentita e la posizione finale è vuota
    return dx <= distanza && dy <= distanza && !(dx == 0 && dy == 0)
    && tavolo[coordFinali.getY()][coordFinali.getX()] == ' ';
}

    /**
     * Metodo per convertire l'input delle coordinate in oggetti Coordinate.
     * @param input l'input in formato stringa (es. "a1").
     * @return le coordinate corrispondenti.
     * @throws IllegalArgumentException se l'input non è valido.
     */
    public static Coordinate parseCoordinate(final String input) throws IllegalArgumentException {
        if (input.length() != 2) {
            throw new IllegalArgumentException("Input coordinate non valido");
        }
        char col = input.charAt(0);
        char row = input.charAt(1);

        int x = col - 'a';
        int y = row - '1';

        if (x < 0 || x >= MAX_COLONNE || y < 0 || y >= MAX_RIGHE) {
            throw new IllegalArgumentException("Coordinate fuori dai limiti");
        }

        return new Tavoliere().new Coordinate(y, x);  // Usa il costruttore della classe Tavoliere
    }
    /**
          * Verifica se le coordinate fornite sono valide.
         * @param coordinate Le coordinate da verificare.
         * @return True se le coordinate sono valide, False altrimenti.
        */
    public boolean sonoCoordinateValide(final Coordinate coordinate) {
        int x = coordinate.getX();
        int y = coordinate.getY();
        return x >= 0 && x < MAX_COLONNE && y >= 0 && y < MAX_RIGHE;
    }
    /**
     *ritorna una posizione del tavoliere in base alle righe e colonne.
     * @param riga
     * @param colonna
     * @return una posizione del tavoliere.
     */
    public char getPosizione(final int riga, final int colonna) {
        return tavolo[riga][colonna];
    }
}
