package it.uniba.app;
import java.util.Scanner;


public final class App {

    private static void displayHelp() {
        System.out.println("Comandi disponibili");
        System.out.println("| /Gioca |  - Nuova Partita");
        System.out.println("| /Vuoto |  - Visualizza il tavoliere vuoto con numerazione");
        System.out.println("| /Tavoliere |  - Visualizza il tavoliere con le pedine e la numerazione");
        System.out.println("| /Qualimosse |  - Anteprima delle mosse possibili di una pedina");
        System.out.println("| /Abbandona |  - Abbandonare la partita");
        System.out.println("| /Esci |  - Chiudi il gioco");
        System.out.println("| /Help |  - Mostra questa guida");
        System.out.print("Inserire un comando tra quelli mostrati: ");    
    }

    private static String exit(Scanner stdin) {
		System.out.println("Sei sicuro di voler chiudere il gioco?: [si/no]");
		String choice = Screen.inserireNome(stdin);
		while (!choice.toLowerCase().equals("si") && !choice.toLowerCase().equals("no")) {			
			System.out.print("Risposta sbagliata. Digita nuovamente la risposta. ");
			System.out.println("Sei sicuro di voler chiudere il gioco?: [si/no]");
			choice = Screen.inserireNome(stdin);
		}
		return choice;
	}
   
    public static void main(final String[] args) {
        Scanner stdin = new Scanner(System.in);
		String choice = new String();
		System.out.println("Digita '/help' per vedere i comandi disponibili.");
		choice = Screen.inserireNome(stdin);
        
        boolean menu = false;
        while(!menu){
            switch (choice.toLowerCase()) {
                case "/gioca":
				    // startNewGame();
                    break;
                case "/vuoto":
				    //showEmptyBoard();
                    break;
                case "/tavoliere":
				    //showBoardWithPieces();
                    break;
                case "/qualimosse":
				    //displayPossibleMoves();
                    break;
                case "/abbandona":
				    //abandonGame();
                    break;
                case "/esci":
				    String scelta = exit(stdin);
				    if(scelta.toLowerCase().equals("si")) {
				    	return;
				    } else {
				    	System.out.println("Digita '/help' per vedere i comandi disponibili.");
				    }
				    break;
                case "/help":
				    displayHelp();
                    break;
            } 
            choice = Screen.inserireNome(stdin); // Leggi una nuova scelta
        }
        stdin.close();
    }

}