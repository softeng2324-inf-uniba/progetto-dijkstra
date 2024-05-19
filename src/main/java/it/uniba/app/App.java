package it.uniba.app;

import java.util.ArrayList;
import java.util.List;

import it.uniba.application_package.*;
import java.io.IOException;

public final class App {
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

        return menu;
    }

   
    private static boolean exit(Screen c) {
        List<String> message = new ArrayList<String>();
        message.add("In questo modo chiuderai definitivamente il gioco,");
        message.add("perdendo anche lo stato della partita corrente.");
        boolean choice = c.chiedi_conferma(message);
        return choice;
    }

    public static void main(final String[] args) {
        try {
            Partita game = null;
            Screen console = new Screen();
            String choice = "";

            List<String> richiesta_default = List.of("\nInserire un comando:");
            List<String> to_print = List.of("Digita '/help' per vedere i comandi disponibili.");

            boolean on_exit = false,
                    on_start = true,
                    aspetta_invio = false,
                    wrong_input = false;

            while (!on_exit) {
                if (!on_start) {

                    // SWITCH DI SELEZIONE SU INPUT
                    switch (choice.toLowerCase()) {
                        case "/gioca":
                            game = Partita.gioca();
                            to_print = new ArrayList<String>();
                            to_print.add("Partita avviata, con successo.\n Comincia il nero.\n");
                            to_print.addAll(game.tavoliere());
                            break;
                        case "/vuoto":// OKAY
                            to_print = Tavoliere.vuoto();
                            break;
                        case "/tavoliere"://
                            if (game != null) {
                                to_print = game.tavoliere();
                            } else
                                to_print = List.of("Dovresti prima avviare una partita con il comando [ /gioca ].");
                            aspetta_invio = true;
                            break;
                        case "/qualimosse":
                            if (game != null) {
                                to_print = game.qualiMosse();
                            } else
                                to_print = List.of("Dovresti prima avviare una partita con il comando [ /gioca ].");
                            aspetta_invio = true;
                            break;
                        case "/abbandona":
                        if (!(game == null)) {
                            if(console.chiedi_conferma(List.of("Abbandonando perderesti a tavolino"))){
                                to_print=game.abbandona();
                                game = null;
                            }
                         }else{
                           to_print = List.of("Dovresti prima avviare una partita con il comando [ /gioca ].");
                         }
                         aspetta_invio=true;
                            break;
                        case "/help":
                            to_print = App.displayHelp();
                            break;
                        case "/esci":
                            if (exit(console))
                                on_exit = true;
                            break;
                        default:
                            wrong_input = true;
                            aspetta_invio = true;
                    }
                    // FINE SWITCH

                } else {
                    on_start = false;
                    Screen.clear();
                }

                // GESTIONE INTERFACCIA
                // non toccare
                if (!on_exit) {
                    if (aspetta_invio) {
                        if (wrong_input) {
                            to_print = List.of("\n Input non valido");
                            wrong_input = false;
                        }
                        console.richiedi_invio(to_print);
                        Screen.clear();
                        aspetta_invio = false;
                        to_print = displayHelp();
                    }

                    Screen.printLines(to_print);
                    try {
                        choice = console.Input(richiesta_default);
                    } catch (IOException ex) {
                        choice = "";
                    }

                    Screen.clear();
                }
                //
            }

            // GESTIONE ERRORE CAUSA IDE
            // Su netbeans non è possibile testare questo programma!
        } catch (

        IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

}