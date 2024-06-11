
package it.uniba.application_package.Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/**
 * << Entity >>
 * classe Coordinate con la gestione delle coordinate del tavoliere.
 */
public final class Coordinate {
    private static final List<Coordinate> NON_BLOCCABILI = Coordinate.getnonbloccabili();

    private static final int MAX_COLONNE = Tavoliere.MAX_COLONNE;
    private static final int MAX_RIGHE = Tavoliere.MAX_RIGHE;

    private int x;
    private int y;

    /**
     * Verifica se le coordinate fornite sono valide.
     *
     * @param x la coordinata x da convalidare.
     * @param y la coordinata y da convalidare
     * @return True se le coordinate sono valide, False altrimenti.
     */
    public static boolean sonoCoordinateValide(final int x, final int y) {
        return x >= 0 && x < MAX_COLONNE && y >= 0 && y < MAX_RIGHE;
    }

    /**
     * Costruttore per inizializzare le coordinate.
     *
     * @param coordY La coordinata Y.
     * @param coordX La coordinata X.
     */
    public Coordinate(final int coordY, final int coordX) throws IllegalArgumentException {
        if (!sonoCoordinateValide(coordX, coordY)) {
            throw new IllegalArgumentException("Coordinate fuori dai limiti");
        }
        this.x = coordX;
        this.y = coordY;
    }

    /**
     * Costruttore per inizializzare le coordinate.
     *
     * @param input l'input in formato stringa (es. "a1").
     * @throws IllegalArgumentException se l'input non è valido.
     */
    public Coordinate(final String input) throws IllegalArgumentException {
        if (input.length() != 2) {
            throw new IllegalArgumentException("Input coordinate non valido");
        }

        char col = input.charAt(0);
        char row = input.charAt(1);

        if (col < 'a' || col >= 'a' + MAX_COLONNE || row < '1' || row >= '1' + MAX_RIGHE) {
            throw new IllegalArgumentException("Caratteri input non validi");
        }

        int cordx = col - 'a';
        int cordy = row - '1';

        if (sonoCoordinateValide(cordx, cordy)) {
            this.x = cordx;
            this.y = cordy;
        } else {
            throw new IllegalArgumentException("Coordinate fuori dai limiti");
        }
    }

    /**
     * Restituisce la coordinata X.
     *
     * @return la coordinata X.
     */
    public int getX() {
        return x;
    }

    /**
     * Restituisce la coordinata Y.
     *
     * @return la coordinata Y.
     */
    public int getY() {
        return y;
    }

    /**
     * Calcola la distanza euclidea tra due coordinate.
     *
     * @param c1 la prima coordinata.
     * @param c2 la seconda coordinata.
     * @return la distanza euclidea tra c1 e c2.
     */
    public static double calcolaDistanza(final Coordinate c1, final Coordinate c2) {
        int deltaX = c2.getX() - c1.getX();
        int deltaY = c2.getY() - c1.getY();
        return Math.sqrt(deltaX * deltaX + deltaY * deltaY);
    }

    /**
     * Verifica se le coordinate fornite sono valide.
     * @param toblock la coordinata x da convalidare.
     * @return True se le coordinate sono bloccabili, False altrimenti.
     */
    public static boolean isBloccabile(final Coordinate toblock) {
        return !NON_BLOCCABILI.contains(toblock);
    }

    private static List<Coordinate> getnonbloccabili() {
        List<Coordinate> nonBloccabilibase = new ArrayList<>();
        nonBloccabilibase.add(new Coordinate(0, 0));
        nonBloccabilibase.add(new Coordinate(MAX_RIGHE - 1, 0));
        nonBloccabilibase.add(new Coordinate(0, MAX_COLONNE - 1));
        nonBloccabilibase.add(new Coordinate(MAX_RIGHE - 1, MAX_COLONNE - 1));

        List<Coordinate> nonBloccabilitotali = new ArrayList<>();
        for (int distanza = 1; distanza <= 2; distanza++) {
            for (Coordinate coordinata : nonBloccabilibase) {
                nonBloccabilitotali.add(coordinata);

                int rigaCorrente = coordinata.getY() - distanza;
                int colonnaCorrente = coordinata.getX() - distanza;
                int lato = distanza * 2 + 1;
                // disegno il lato superiore
                for (int counter = 1; counter < lato; counter++) {
                    try {
                        Coordinate attuale = new Coordinate(rigaCorrente, colonnaCorrente);
                        nonBloccabilitotali.add(attuale);
                    } catch (Exception e) {
                        // skip add
                    }
                    colonnaCorrente++;
                }
                // mi muovo verso il basso
                for (int counter = 1; counter < lato; counter++) {
                    try {
                        Coordinate attuale = new Coordinate(rigaCorrente, colonnaCorrente);
                        nonBloccabilitotali.add(attuale);
                    } catch (Exception e) {
                        // skip add
                    }
                    rigaCorrente++;
                }
                // mi muovo verso sinistra
                for (int counter = 1; counter < lato; counter++) {
                    try {
                        Coordinate attuale = new Coordinate(rigaCorrente, colonnaCorrente);
                        nonBloccabilitotali.add(attuale);
                    } catch (Exception e) {
                        // skip add
                    }
                    colonnaCorrente--;
                }
                // vado verso su
                for (int counter = 1; counter < lato; counter++) {
                    try {
                        Coordinate attuale = new Coordinate(rigaCorrente, colonnaCorrente);
                        nonBloccabilitotali.add(attuale);
                    } catch (Exception e) {
                        // skip add
                    }
                    rigaCorrente--;
                }
            }
        }
        return nonBloccabilitotali;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Coordinate that = (Coordinate) obj;
        return x == that.x && y == that.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

     /**
     * Metodo per ottenere una rappresentazione testuale delle coordinate.
     *
     * @return Le coordinate nel formato "(x, y)".
     */
    @Override
    public String toString() {
        int coordx = x + 'A';
        int coordy = y + '1';
        return "" + (char) coordx + (char) coordy;
    }
}
