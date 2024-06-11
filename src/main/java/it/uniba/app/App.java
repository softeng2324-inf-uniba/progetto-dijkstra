package it.uniba.app;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import it.uniba.application_package.Boundary.Screen;
import it.uniba.application_package.Entity.Coordinate;
import it.uniba.application_package.Entity.Partita;
import it.uniba.application_package.Entity.Tavoliere;

/**
 * << Control >>.
 * Classe App per la gestione del menu.
 * gestisce il core del gioco.
 */
public final class App {
    private static final String GAMENOTSTARTERROR = "Dovresti prima avviare una partita con il comando [ /gioca ].";
    private static final String COMMANDBLOCKEDERROR = "Non puoi utilizzare questo comando durante una partita.";
    private static final String NOTBLOCKABLECOORDERROR = "La coordinata inserita non puo essere bloccata";
    private static final String NOTBLOCKEDCOORDERROR = "Non risultano esserci coordinate bloccate";
    private static final String EXCEEDBLOCKERROR = "Si può bloccare al massimo " + Tavoliere.MAXBLOCCABILI + " caselle";
    private static final String DEFAULTREQUEST = "\nInserire un comando:";
    // Costruttore privato per impedire l'istanza
    private App() {
    }

    /**
     * Mostra l'elenco dei comandi disponibili.
     * @return lista di comandi di aiuto.
     */
    private static List<String> displayHelp() {
        ArrayList<String> menu = new ArrayList<String>();
        menu.add("Comandi disponibili");
        menu.add("| /gioca |  - Nuova Partita");
        menu.add("| /abbandona |  - Abbandonare la partita");
        menu.add("| /vuoto |  - Visualizza il tavoliere vuoto con numerazione");
        menu.add("| /tavoliere |  - Visualizza il tavoliere con le pedine e la numerazione");
        menu.add("| /qualimosse |  - Anteprima delle mosse possibili di una pedina");
        menu.add("| /tempo |  - Mostra il tempo trascorso");
        menu.add("| /esci |  - Chiudi il gioco");
        menu.add("| /storico |  - Mostra lo storico delle mosse ");
        menu.add("| /blocca [coord] |  - blocca una specifica coordinata(Es: \"/blocca a1\") ");
        menu.add("| /sblocca |  - Sblocca tutte le caselle bloccate ");
        menu.add("| /help |  - Mostra questa guida");
        
        return menu;
    }

    /**
     * Chiede conferma per uscire dal gioco.
     * @param c l'oggetto Screen utilizzato per interagire con l'utente.
     * @return true se l'utente conferma, false altrimenti.
     */
    private static boolean exit(final Screen c) {
        List<String> message = new ArrayList<String>();
        message.add("In questo modo chiuderai definitivamente il gioco,");
        message.add("perdendo anche lo stato della partita corrente.");
        boolean choice = c.chiediConferma(message);
        return choice;
    }

    /**
     * Metodo main dell'applicazione. Gestisce i comandi dell'utente.
     * @param args gli argomenti della riga di comando.
     */
    public static void main(final String[] args) {
        try {
            Partita game = null;
            Screen console = new Screen();
            String choice = "";
            List<Coordinate> dabloccare = new ArrayList<>();
            List<String> toPrint = new ArrayList<String>();
            toPrint.add("Digita '/help' per vedere i comandi disponibili.");
            while (!console.getonExit()) {
                if (!console.getonStart()) {
                    toPrint.clear();
                    if (game != null) {
                        toPrint = game.tavoliere();
                    }
                    choice = choice.toLowerCase();
                    try {
                        if (choice.matches("^/gioca$")) {
                            boolean confermato = true;
                            if (game != null) {
                                String richiesta1 = "Hai già una partità avviata.\n";
                                richiesta1 += "Se continui questa verrà cancellata e ne inizierai una nuova.";
                                confermato = console.chiediConferma(List.of(richiesta1));
                            }
                            toPrint.clear();
                            if (confermato) {
                                game = Partita.gioca(dabloccare);
                                toPrint.add("Partita avviata, con successo.");
                            }
                            toPrint.addAll(game.tavoliere());
                        } else if (choice.matches("/vuoto")) {
                            toPrint = Tavoliere.vuoto();
                            console.setaspettaInvio(true);
                        } else if (choice.matches("^/tavoliere$")) {
                            if (game != null) {
                                toPrint = game.tavoliere();
                                console.setaspettaInvio(true);
                            } else {
                                throw new IllegalArgumentException(GAMENOTSTARTERROR);
                            }
                        } else if (choice.matches("^/tempo$")) {
                            if (game != null) {
                                toPrint = game.mostraTempo();
                                console.setaspettaInvio(true);
                            } else {
                                throw new IllegalArgumentException(GAMENOTSTARTERROR);
                            }
                        } else if (choice.matches("^/qualimosse$")) {
                            if (game != null) {
                                toPrint = game.qualiMosse();
                                console.setaspettaInvio(true);
                            } else {
                                throw new IllegalArgumentException(GAMENOTSTARTERROR);
                            }
                        } else if (choice.matches("^/abbandona$")) {
                            if (!(game == null)) {
                                if (console.chiediConferma(List.of("Abbandonando perderesti a tavolino"))) {
                                    toPrint = game.abbandona();
                                    game = null;
                                    dabloccare.clear();
                                    console.setaspettaInvio(true);
                                }
                            } else {
                                throw new IllegalArgumentException(GAMENOTSTARTERROR);
                            }
                        } else if (choice.matches("^/help$|^--help$|^-h$")) {
                            toPrint = displayHelp();
                            if (game != null) {
                                console.setaspettaInvio(true);
                            }
                        } else if (choice.matches("^/esci$")) {
                            if (exit(console)) {
                                console.setonExit(true);
                            }
                        } else if (choice.matches("^/storico$")) {
                            if (game != null) {
                                toPrint = game.getStorico();
                                console.setaspettaInvio(true);
                            } else {
                                throw new IllegalArgumentException(GAMENOTSTARTERROR);
                            }
                        } else if (choice.matches("^[a-g][1-7]-[a-g][1-7]$")) {
                            if (game != null) {
                                String[] parts = choice.split("-");
                                game.eseguiMossa(new Coordinate(parts[0]), new Coordinate(parts[1]));
                                toPrint = game.tavoliere();
                                if (!game.finePartitaSeTavolierePieno().isEmpty()) {
                                    toPrint.addAll(game.finePartitaSeTavolierePieno());
                                    console.setaspettaInvio(true);
                                    game = null;
                                    dabloccare.clear();
                                }
                            } else {
                                throw new IllegalArgumentException(GAMENOTSTARTERROR);
                            }
                        } else if (choice.matches("^/blocca\\s[a-g][1-7]$")) {
                            if (game == null) {
                                String[] parts = choice.split("\\s");
                                Coordinate toblock = new Coordinate(parts[1]);
                                if (Coordinate.isBloccabile(toblock)) {
                                    if (dabloccare.size() < Tavoliere.MAXBLOCCABILI) {
                                        dabloccare.add(toblock);
                                        String messagio = "Coordinata ";
                                        messagio += toblock;
                                        messagio += " bloccata con successo,\n avvia una partita per verificarlo";
                                        toPrint.add(messagio);
                                        console.setaspettaInvio(true);
                                    } else {
                                        throw new IllegalArgumentException(EXCEEDBLOCKERROR);
                                    }
                                } else {
                                    throw new IllegalArgumentException(NOTBLOCKABLECOORDERROR);
                                }
                            } else {
                                throw new IllegalArgumentException(COMMANDBLOCKEDERROR);
                            }
                        } else if (choice.matches("^/sblocca$")) {
                            if (game == null) {
                                if (!dabloccare.isEmpty()) {
                                    dabloccare.clear();
                                    String messagio = "Tutte le caselle sono ora disponibili, ";
                                    messagio += "\n avvia una partita per verificarlo";
                                    toPrint.add(messagio);
                                    console.setaspettaInvio(true);
                                } else {
                                    throw new IllegalArgumentException(NOTBLOCKEDCOORDERROR);
                                }
                            } else {
                                throw new IllegalArgumentException(COMMANDBLOCKEDERROR);
                            }
                        } else {
                            console.setwrongInput(true);
                            console.setaspettaInvio(true);
                        }
                    } catch (Throwable e) {
                        toPrint.clear();
                        toPrint.add(e.getMessage());
                        console.setaspettaInvio(true);
                    }
                } else {
                    console.setonStart(false);
                    Screen.clear();
                }
                choice = gestisciIO(console, game, toPrint);
            }
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }


    private static String gestisciIO(final Screen console, final Partita game, final List<String> toPrint) {
        String choice = "";
        if (!console.getonExit()) {
            if (console.getaspettaInvio()) {
                if (console.getwrongInput()) {
                    console.richiediInvio(List.of("\n Input non valido"));
                    console.setwrongInput(false);
                } else {
                    console.richiediInvio(toPrint);
                }
                console.setaspettaInvio(false);
                if (game == null) {
                    Screen.printLines(displayHelp());
                } else {
                    Screen.printLines(game.tavoliere());
                }
            } else {
                Screen.printLines(toPrint);
            }
            if (game != null && game.mosseDisponibili()) {
                console.richiediInvio(List.of("Non hai mosse disponibili, il turno passa all'avversario."));
                Screen.printLines(game.tavoliere());
                game.cambiaTurno();
            } else {
                try {
                    choice = console.input(List.of(DEFAULTREQUEST));
                } catch (IOException ex) {
                    choice = "";
                }
            }
            Screen.clear();
        }
        return choice.toLowerCase();
    }

}
