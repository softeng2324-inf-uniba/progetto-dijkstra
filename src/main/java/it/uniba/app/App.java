package it.uniba.app;

import java.util.ArrayList;
import java.util.List;

import it.uniba.application_package.*;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class App {
    private static List<String> displayHelp() {
        ArrayList<String> menu = new ArrayList<String>();
        menu.add("Comandi disponibili");
        menu.add("| /Gioca |  - Nuova Partita");
        menu.add("| /Vuoto |  - Visualizza il tavoliere vuoto con numerazione");
        menu.add("| /Tavoliere |  - Visualizza il tavoliere con le pedine e la numerazione");
        menu.add("| /Qualimosse |  - Anteprima delle mosse possibili di una pedina");
        menu.add("| /Abbandona |  - Abbandonare la partita");
        menu.add("| /Esci |  - Chiudi il gioco");
        menu.add("| /Help |  - Mostra questa guida");

        return menu;
    }

    private static boolean exit(Screen c) {
		boolean choice = c.chiedi_conferma("Sei sicuro di voler chiudere il gioco?");
        return choice;
    }
   
    public static void main(final String[] args) {
        try {
            Partita game = null;
            Screen console = new Screen();
            List<String> richiesta_default = List.of("\nInserire un comando:");
            
            List<String> to_print = List.of("Digita '/help' per vedere i comandi disponibili.");
            String choice = console.Input(to_print);
            boolean on_exit = false;
            boolean aspetta_invio = true;
            
            while(!on_exit){
                switch (choice.toLowerCase()) {
                    case "/gioca":
                        game = Partita.gioca();
                        //devo fare altre cose
                        //...forse
                        break;
                    case "/vuoto"://OKAY
                        Screen.clear();
                        to_print = Tavoliere.vuoto();
                        break;
                    case "/tavoliere"://
                        Screen.clear();
                        if (game != null) {
                            to_print = game.tavoliere();
                        }
                        break;
                    case "/qualimosse":
                        //displayPossibleMoves();
                        break;
                    case "/abbandona":
                        //abandonGame();
                        break;
                    case "/help":
                        to_print = App.displayHelp();
                        to_print.addAll(richiesta_default);
                        break;
                    case "/esci":
                        if(exit(console))
                            on_exit=true;
                        break;
                    default:
                        Screen.printLines(List.of("\n Input non valido"));
                        aspetta_invio = true;
                }
                if (!on_exit) {
                    if (aspetta_invio) {
                        console.richiedi_invio();
                        Screen.clear();
                        aspetta_invio = false;
                    }
                    
                    Screen.printLines(to_print);
                    choice = console.Input(richiesta_default);
                }
            }
        } catch (IOException ex) {
            Logger.getLogger(App.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}