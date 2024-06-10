package it.uniba.application_package.Boundary;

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
    private boolean onExit;
    private boolean onStart;
    private boolean aspettaInvio;
    private boolean wrongInput;

    /**
     * Cancella lo schermo della console.
     */
    public static void clear() {
        System.out.println("\033[2J\033[1;1H");
    }
    /**
     * metodo set.
     * @param val
     */
    public void setaspettaInvio(final boolean val) {
        this.aspettaInvio = val;
    }
    /**
     * metodo set.
     * @param val
     */
    public void setwrongInput(final boolean val) {
        this.wrongInput = val;
    }
    /**
     * metodo set.
     * @return
     */
    public void setonExit(final boolean val) {
        this.onExit = val;
    }
    /**
     * metodo set.
     * @return
     */
    public void setonStart(final boolean val) {
        this.onStart = val;
    }
    /**
     * metodo get.
     * @return onExit.
     */
    public boolean getonExit() {
        return onExit;
    }
    /**
     * @param
     */
    public boolean getonStart() {
        return onStart;
    }
    /**
     * @param
     */
    public boolean getaspettaInvio() {
        return aspettaInvio;
    }
    /**
     * @param
     */
    public boolean getwrongInput() {
        return wrongInput;
    }

    /**
     * Stampa una lista di messaggi sulla console.
     * @param messaggio la lista di messaggi da stampare
     */
    public static void printLines(final List<String> messaggio) {
        for (String line : messaggio) {
            System.out.println(line);
        }
    }

    /**
     * Costruttore della classe Screen.
     * @throws IOException se non è disponibile nessuna console
     */
    public Screen() throws IOException {
        onExit = false;
        onStart = true;
        aspettaInvio = false;
        wrongInput = false;
        con = System.console();
        if (con == null) {
            throw new IOException("Nessuna console disponibile");
        }
    }

    /**
     * Aspetta l'input dell'utente con un messaggio predefinito.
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
     * pulisce lo schermo e stampa il report finale.
     *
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
}
