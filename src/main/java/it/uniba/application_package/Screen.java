package it.uniba.application_package;

import java.io.Console;
import java.io.IOException;
import java.util.List;

package it.uniba.application_package.utils;


import java.io.Console;
import java.io.IOException;
import java.util.List;

/**
 * << Boundary >>
 * Classe per gestire l'interfaccia console.
 */
public final class Screen {
    private final Console con;
    private static final int TAVOLIERE_LIMITE = 7;

    /**
     * Cancella lo schermo della console.
     */
    public static void clear() {
        System.out.println("\033[2J\033[1;1H");
    }

    /**
     * Stampa una lista di messaggi sulla console.
     *
     * @param messaggio la lista di messaggi da stampare
     */
    public static void printLines(final List<String> messaggio) {
        for (String line : messaggio) {
            System.out.println(line);
        }
    }

    /**
     * Costruttore della classe Screen.
     *
     * @throws IOException se non è disponibile nessuna console
     */
    public Screen() throws IOException {
        con = System.console();
        if (con == null) {
            throw new IOException("Nessuna console disponibile");
        }
    }
    /**
     * pulisce lo schermo e stampa il report finale.
     * @param report
     */
    public static void mostraReportFinale(final List<String> report) {
        // Pulisce lo schermo
        clear();
        // Stampa ogni linea del report
        for (String line : report) {
            System.out.println(line);
        }
    }

    /**
     * Aspetta l'input dell'utente con un messaggio predefinito.
     *
     * @param stringaPreInput il messaggio da mostrare prima dell'input
     * @return l'input dell'utente
     */
    private String aspettaInput(final String stringaPreInput) {
        String input = "";
        con.flush();
        input = con.readLine(stringaPreInput);
        return input;
    }

    /**
     * Richiede all'utente di premere Invio per continuare.
     *
     * @param message la lista di messaggi da mostrare prima di richiedere l'invio
     */
    public void richiediInvio(final List<String> message) {
        Screen.printLines(message);
        con.printf("\nPremi Invio per continuare.");
        con.readPassword();
    }

    /**
     * Chiede conferma all'utente con un messaggio.
     *
     * @param message la lista di messaggi da mostrare per la conferma
     * @return true se l'utente conferma, false altrimenti
     */
    public boolean chiediConferma(final List<String> message) {
        boolean inputValido = false;
        boolean conferma = false;
        String input = "";
        char carattere;
        while (!inputValido) {
            clear();
            printLines(message);
            input = aspettaInput("\nSei sicuro di volere continuare? (s/n)\n");
            try {
                if (!input.isEmpty()) {
                    input = input.toLowerCase();
                    carattere = input.charAt(0);
                    switch (carattere) {
                        case 's':
                            conferma = true;
                            inputValido = true;
                            break;
                        case 'n':
                            conferma = false;
                            inputValido = true;
                            break;
                        default:
                            throw new IOException();
                    }
                }
            } catch (IOException e) {
                aspettaInput("\n Input non riconosciuto, inserire solo 's' o 'n'. ");
            }
        }
        clear();
        return conferma;
    }

    /**
     * Legge l'input dell'utente con un messaggio.
     *
     * @param messaggio la lista di messaggi da mostrare prima di richiedere l'input
     * @return l'input dell'utente
     * @throws IOException se c'è un problema con la lettura dell'input
     */
    public String input(final List<String> messaggio) throws IOException {
        String input = "";
        Screen.printLines(messaggio);
        input = this.aspettaInput("");
        // Converti l'input in minuscolo e assegnalo alla stessa variabile
        input = input.toLowerCase();
        try {
            input.length();
        } catch (Exception e) {
            throw new IOException("Don't fuck with my program");
        }
        return input;
    }

    /**
     * Metodo placeholder per gestire la fine del gioco.
     *
     * @param partita la partita corrente
     */
    public static void giocoFinito(final Partita partita) {
        throw new UnsupportedOperationException("Unimplemented method 'giocoFinito'");
    }

    /**
     * Converte l'input delle coordinate in un oggetto Coordinate.
     *
     * @param input la stringa di input rappresentante le coordinate, deve essere di
     *              lunghezza 2.
     * @return un oggetto Coordinate corrispondente all'input.
     * @throws IllegalArgumentException se l'input non è valido o le coordinate sono
     *                                  fuori dai limiti.
     */
    private Tavoliere.Coordinate parseCoordinate(final String input) throws IllegalArgumentException {
        if (input.length() != 2) {
            throw new IllegalArgumentException("Input coordinate non valido");
        }
        char col = input.charAt(0);
        char row = input.charAt(1);

        int x = col - 'a';
        int y = row - '1';

        if (x < 0 || x >= TAVOLIERE_LIMITE || y < 0 || y >= TAVOLIERE_LIMITE) {
            throw new IllegalArgumentException("Coordinate fuori dai limiti");
        }

        return new Tavoliere().new Coordinate(y, x); // Usa il costruttore della classe Tavoliere
    }

    /**
     * Questo metodo richiede una mossa dall'utente, elabora l'input ed esegue la
     * mossa nel gioco.
     * Il metodo richiede ripetutamente l'input dell'utente fino a quando non viene
     * fornita una mossa valida.
     * Il formato di input previsto è "a1-a2" dove a1 e a2 sono coordinate sulla
     * scacchiera.
     * Se la mossa è valida, la scacchiera viene aggiornata e visualizzata. In caso
     * contrario, l'utente deve riprovare.
     *
     * @param partita l'istanza corrente del gioco su cui eseguire la mossa
     */
    public void richiediMossa(final Partita partita) {
        boolean mossaValida = false;
        while (!mossaValida) {
            try {
                String input = aspettaInput("Inserire un comando: ");
                String[] parts = input.split("-");
                if (parts.length == 2) {
                    Tavoliere.Coordinate coordIniziali = parseCoordinate(parts[0]);
                    Tavoliere.Coordinate coordFinali = parseCoordinate(parts[1]);
                    mossaValida = partita.eseguiMossaDuplicazione(coordIniziali, coordFinali, TipoMossa.DUPLICAZIONE);
                    if (!mossaValida) {
                        System.out.println("Mossa non valida. Riprova.");
                    } else {
                        List<String> statoTavoliere = partita.tavoliere();
                        Screen.printLines(statoTavoliere);
                    }
                } else {
                    System.out.println("Formato input non valido. Usa il formato a1-a2.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Input non valido. Riprova.");
            }
        }
    }
    class Movimento {
        private Tavoliere.Coordinate coordIniziali;
        private Tavoliere.Coordinate coordFinali;
        private TipoMossa tipoMossa;

        Movimento(final TipoMossa tipoMosse, final Tavoliere.Coordinate cdIniziale,
                final Tavoliere.Coordinate cdFinale) {
            this.tipoMossa = tipoMosse;
            this.coordIniziali = cdIniziale;
            this.coordFinali = cdFinale;
        }

        public Coordinate getcoordInziali() {
            return coordIniziali;
        }

        public Coordinate getcoordFinali() {
            return coordFinali;
        }

        public TipoMossa getTipoMossa() {
            return tipoMossa;
        }
    }
}
