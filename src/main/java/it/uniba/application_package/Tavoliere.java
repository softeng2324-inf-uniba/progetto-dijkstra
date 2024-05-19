package it.uniba.application_package;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Tavoliere {
    public class Coordinate {
        protected int x;
        protected int y;

        public Coordinate(int y, int x) {
            this.x = x;
            this.y = y;
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[41m";
    public static final String ANSI_YELLOW = "\u001B[43m";
    public static final String ANSI_PURPLE = "\u001B[45m";

    private static final int MAX_RIGHE = 7;
    private static final int MAX_COLONNE = 7;
    
    public final static char[][] matrix = {
        {' ', ' ', ' ', ' ', 'A', ' ', ' ', ' ', 'B', ' ', ' ', ' ', 'C', ' ', ' ', ' ', 'D', ' ', ' ', ' ', 'E', ' ', ' ', ' ', 'F', ' ', ' ', ' ', 'G', ' ', ' '},
        {' ', ' ', '╔', '═', '═', '═', '╦', '═', '═', '═', '╦', '═', '═', '═', '╦', '═', '═', '═', '╦', '═', '═', '═', '╦', '═', '═', '═', '╦', '═', '═', '═', '╗', ' ', ' '},
        {'1', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '1'},
        {' ', ' ', '╠', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╣', ' ', ' '},
        {'2', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '2'},
        {' ', ' ', '╠', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╣', ' ', ' '},
        {'3', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '3'},
        {' ', ' ', '╠', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╣', ' ', ' '},
        {'4', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '4'},
        {' ', ' ', '╠', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╣', ' ', ' '},
        {'5', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '5'},
        {' ', ' ', '╠', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╣', ' ', ' '},
        {'6', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '6'},
        {' ', ' ', '╠', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╬', '═', '═', '═', '╣', ' ', ' '},
        {'7', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '#', ' ', '║', ' ', '7'},
        {' ', ' ', '╚', '═', '═', '═', '╩', '═', '═', '═', '╩', '═', '═', '═', '╩', '═', '═', '═', '╩', '═', '═', '═', '╩', '═', '═', '═', '╩', '═', '═', '═', '╝', ' ', ' '},
        {' ', ' ', ' ', ' ', 'A', ' ', ' ', ' ', 'B', ' ', ' ', ' ', 'C', ' ', ' ', ' ', 'D', ' ', ' ', ' ', 'E', ' ', ' ', ' ', 'F', ' ', ' ', ' ', 'G', ' ', ' '},
        };

    char[][] tavolo = new char[7][7];
    
    public Tavoliere() {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                this.tavolo[i][j] = ' ';
            }
        }
        prepara_per_iniziare();
    }

    private final void prepara_per_iniziare(){
        this.tavolo[0][0]= Giocatore.P_nera;
        this.tavolo[6][6]= Giocatore.P_nera;
        this.tavolo[0][6]= Giocatore.P_bianca;
        this.tavolo[6][0]= Giocatore.P_bianca;
    }

    public static List<String> vuoto(){
        List<String> tabella = new ArrayList<>();
        for (char[] riga : matrix) {
            String line = new String();
            for (char carattere: riga) {
                if (carattere == '#')
                    line += ' ';
                else
                    line += carattere;
            }
            tabella.add(line);
           
        }

        return tabella;
    }

    public List<String> mostraTavoliere() {
        List<String> tabella = new ArrayList<>();
        int real_righe = 0;
        for (char[] riga : matrix) {
            String line = "";
            int colonne = 0;
            for (char carattere : riga) {
                if (carattere == '#') {
                    line += this.tavolo[real_righe][colonne];
                    colonne++;
                } else {
                    line += carattere;
                }
            }
            if (colonne == 7) {
                real_righe++;
            }
            tabella.add(line);
           
        }
        return tabella;
    }

    public List<Coordinate> get_coord_all(char pedina){
        List<Coordinate> coord = new ArrayList();
        for(int riga = 0; riga < MAX_RIGHE; riga++){
            for(int colonna = 0; colonna < MAX_COLONNE; colonna++){
                if(tavolo[riga][colonna] == pedina)
                    coord.add(new Coordinate(riga, colonna));
            }
        }
        return coord;
    }
      
    public void posiziona(int i, int j, char pedina) {}
   
    public List<String> qualiMosse(char pedina) {
        List<Coordinate> c_list = this.get_coord_all(pedina);
        String[][] colors = this.get_color_matrix(c_list);
        List<String> tabella = new ArrayList<>();
        int real_righe = 0;
        for (char[] riga : matrix) {
            String line = "";
            int colonne = 0;
            for (char carattere : riga) {
                if (carattere == '#') {
                    if(colors[real_righe][colonne]!= null){
                        line+= colors[real_righe][colonne];
                    }
                    line += this.tavolo[real_righe][colonne];
                    line += Tavoliere.ANSI_RESET;
                    colonne++;
                } else {
                    line += carattere;
                }
            }
            if (colonne == 7) {
                real_righe++;
            }
            tabella.add(line);
        }
        return tabella;
    }

    
    private String[][] get_color_matrix(List<Coordinate> c_list){
        String [][] matrix_definitiva = new String[MAX_RIGHE][MAX_COLONNE];
        for(Coordinate c:c_list){
            merge(matrix_definitiva, disegna_quadrato(c, 1, Tavoliere.ANSI_YELLOW));
            merge(matrix_definitiva, disegna_quadrato(c, 2, Tavoliere.ANSI_RED));
        }
                  
        return matrix_definitiva;
    }
    
    private void merge(String[][] dst, String[][] to_merge) {
        for(int riga = 0; riga < MAX_RIGHE; riga++){
            for(int colonna = 0; colonna < MAX_COLONNE; colonna++){
                if(dst[riga][colonna] != to_merge[riga][colonna]){
                    if(dst[riga][colonna] == null)
                        dst[riga][colonna] = to_merge[riga][colonna];
                    else if(to_merge[riga][colonna] == null)
                        continue;
                    else
                        dst[riga][colonna]= Tavoliere.ANSI_PURPLE;
                }
            }
        }
    }
    
    public String [][] disegna_quadrato(Coordinate c,int distance, String colore){
        String[][] lv_parziale = new String[MAX_RIGHE][MAX_COLONNE];
        //mi posiziono all'angolo sup sinistro
        int riga_corrente = c.y - distance;
        int colonna_corrente = c.x - distance;
        int lato = distance*2+1;
        //disegno il lato superiore
        for(int counter = 1; counter < lato; counter++){
            if (possibile(riga_corrente, colonna_corrente)) {
                lv_parziale[riga_corrente][colonna_corrente] = colore;
            }
            colonna_corrente++;
        }
        //mi muovo verso il basso
        for(int counter = 1; counter < lato; counter++){
            if (possibile(riga_corrente, colonna_corrente)) {
                lv_parziale[riga_corrente][colonna_corrente] = colore;
            }
            riga_corrente++;
        }
        //mi muovo verso sinistra
        for(int counter = 1; counter < lato; counter++){
            if (possibile(riga_corrente, colonna_corrente)) {
                lv_parziale[riga_corrente][colonna_corrente] = colore;
            }
            colonna_corrente--;
        }
        //vado verso su
        for(int counter = 1; counter < lato; counter++){
            if (possibile(riga_corrente, colonna_corrente)) {
                lv_parziale[riga_corrente][colonna_corrente] = colore;
            }
            riga_corrente--;
        }
        //disegno finito
        return lv_parziale;
    }
    
    private boolean possibile(int riga, int colonna) {
        if(riga < MAX_RIGHE && riga >= 0)
            if(colonna < MAX_COLONNE && colonna >= 0)
                if(this.tavolo[riga][colonna] == ' ')
                    return true;
        return false;
    }
}