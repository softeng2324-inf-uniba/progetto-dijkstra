package it.uniba.app;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import it.uniba.application_package.GameCore.Coordinate;
import it.uniba.application_package.GameCore.Partita;
import it.uniba.application_package.GameCore.Tavoliere;
import it.uniba.application_package.utils.Screen;

/**
 * << Control >>.
 * Classe App per la gestione del menu.
 * gestisce il core del gioco.
 */
public final class App {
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
        menu.add("| /vuoto |  - Visualizza il tavoliere vuoto con numerazione");
        menu.add("| /tavoliere |  - Visualizza il tavoliere con le pedine e la numerazione");
        menu.add("| /qualimosse |  - Anteprima delle mosse possibili di una pedina");
        menu.add("| /abbandona |  - Abbandonare la partita");
        menu.add("| /esci |  - Chiudi il gioco");
        menu.add("| /help |  - Mostra questa guida");
        menu.add("| /tempo |  - Mostra il tempo trascorso");
        menu.add("| /storico |  - Mostra lo storico delle mosse ");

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
            List<String> richiestaDefault = List.of("\nInserire un comando:");
            List<String> toPrint = new ArrayList<String>();
            toPrint.add("Digita '/help' per vedere i comandi disponibili.");
            boolean onExit = false;
            boolean onStart = true;
            boolean aspettaInvio = false;
            boolean wrongInput = false;
            while (!onExit) {
                if (!onStart) {
                    if (game != null) {
                        toPrint = game.tavoliere();
                    }
                    switch (choice.toLowerCase()) {
                        case "/gioca":
                            boolean confermato = true;
                            if (game != null) {
                                toPrint.clear();
                                toPrint.add("Hai già una partità avviata.");
                                toPrint.add("se continui questa verrà cancellata e ne inizierai una nuova.");
                                confermato = console.chiediConferma(toPrint);
                            }
                            toPrint.clear();
                            if (confermato) {
                                game = Partita.gioca();
                                toPrint.add("Partita avviata, con successo.");
                            }
                            toPrint.addAll(game.tavoliere());
                            break;
                        case "/vuoto":// OKAY
                            toPrint = Tavoliere.vuoto();
                            aspettaInvio = true;
                            break;
                        case "/tavoliere":
                            if (game != null) {
                                toPrint = game.tavoliere();
                            } else {
                                toPrint = List.of("Dovresti prima avviare una partita con il comando [ /gioca ].");
                            }
                            aspettaInvio = true;
                            break;
                        case "/tempo":
                            if (game != null) {
                                toPrint = game.mostraTempo();
                            } else {
                                toPrint = List.of("Dovresti prima avviare una partita con il comando [ /gioca ].");
                            }
                            aspettaInvio = true;
                            break;
                        case "/qualimosse":
                            if (game != null) {
                                toPrint = game.qualiMosse();
                            } else {
                                toPrint = List.of("Dovresti prima avviare una partita con il comando [ /gioca ].");
                            }
                            aspettaInvio = true;
                            break;
                        case "/abbandona":
                            if (!(game == null)) {
                                if (console.chiediConferma(List.of("Abbandonando perderesti a tavolino"))) {
                                    toPrint = game.abbandona();
                                    game = null;
                                }
                            } else {
                                toPrint = List.of("Dovresti prima avviare una partita con il comando [ /gioca ].");
                            }
                            aspettaInvio = true;
                            break;
                        case "/help":
                        case "--help":
                        case "-h":
                            toPrint = displayHelp();
                            if (game != null) {
                                aspettaInvio = true;
                            }
                            break;
                        case "/esci":
                            if (exit(console)) {
                                onExit = true;
                            }
                            break;
                            case "/storico":
                            if (game != null) {
                                toPrint = game.getStorico();
                            } else {
                                toPrint = List.of("Dovresti prima avviare una partita con il comando [ /gioca ].");
                            }
                            aspettaInvio = true;
                            break;
                        default:
                            if (game != null && choice.matches("^[a-g][1-7]-[a-g][1-7]$")) {
                                String[] parts = choice.split("-");
                                Coordinate coordIniziali = new Coordinate(parts[0]);
                                Coordinate coordFinali = new Coordinate(parts[1]);
                                try {
                                    game.eseguiMossa(coordIniziali, coordFinali);
                                    toPrint = game.tavoliere();
                                    List<String> reportFinale = game.finePartitaSeTavolierePieno();
                                    if (!reportFinale.isEmpty()) {
                                        Screen.mostraReportFinale(reportFinale);
                                        game = null;
                                        aspettaInvio = true;
                                    }
                                } catch (Throwable e) {
                                    toPrint = List.of(e.getMessage());
                                    aspettaInvio = true;
                                }
                            } else {
                                wrongInput = true;
                                aspettaInvio = true;
                            }
                    }
                } else {
                    onStart = false;
                    Screen.clear();
                }
                if (!onExit) {
                    if (aspettaInvio) {
                        if (wrongInput) {
                            toPrint = List.of("\n Input non valido");
                            wrongInput = false;
                        }
                        console.richiediInvio(toPrint);
                        Screen.clear();
                        aspettaInvio = false;
                        if (game == null) {
                            toPrint = displayHelp();
                        } else {
                            toPrint = game.tavoliere();
                        }
                    }
                    Screen.printLines(toPrint);
                    if (game != null && game.mosseDisponibili()) {
                        toPrint = List.of("Non hai mosse disponibili, il turno passa all'avversario.");
                        console.richiediInvio(toPrint);
                        aspettaInvio = false;
                        Screen.printLines(game.tavoliere());
                        choice = console.input(richiestaDefault);
                    } else {
                        try {
                            choice = console.input(richiestaDefault);
                        } catch (IOException ex) {
                            choice = "";
                        }
                    }
                    Screen.clear();
                }
            }
            // GESTIONE ERRORE CAUSA IDE Su netbeans non è possibile testare questo programma!
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }
}

