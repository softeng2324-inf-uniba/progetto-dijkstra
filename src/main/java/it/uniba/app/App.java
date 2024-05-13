package it.uniba.app;

/**
 * Main class of the application.
 */
public final class App {

    /**
     * Get a greeting sentence.
     *
     * @return the "Hello World!" string.
     */
    public String getGreeting() {
        return "Hello World!!!";
    }
    /** 
     * Display available commands.
     */
    private static void displayHelp() {
        System.out.println("Comandi disponibili");
        System.out.println("(1) - Nuova Partita");
        System.out.println("(2) - Visualizza il tavoliere vuoto con numerazione");
        System.out.println("(3) - Visualizza il tavoliere con le pedine e la numerazione");
        System.out.println("(4) - Anteprima delle mosse possibili di una pedina");
        System.out.println("(5) - Abbandonare la partita");
        System.out.println("(6) - Chiudi il gioco");
        System.out.println("help - Mostra questa guida");
    
    }

    /**
     * Entrypoint of the application.
     *
     * @param args command line arguments
     */
    public static void main(final String[] args) {
        if (args.length > 0) {
            switch (args[0].toLowerCase()) {
                case "1":
                    startNewGame();
                    break;
                case "2":
                    showEmptyBoard();
                    break;
                case "3":
                    showBoardWithPieces();
                    break;
                case "4":
                    displayPossibleMoves();
                    break;
                case "5":
                    abandonGame();
                    break;
                case "6":
                    closeGame();
                    break;
                case "help":
                    displayHelp();
                    break;
                default:
                    System.out.println(new App().getGreeting());
                    System.out.println("Comando non riconosciuto. Digita 'help' per vedere i comandi disponibili.");
            }
        } else {
            System.out.println(new App().getGreeting());
            System.out.println("Per vedere i comandi disponibili, digita 'help'.");
        }
    }

    private static void startNewGame() {
        System.out.println("Iniziare una nuova partita...");
        // Implementazione
    }

    private static void showEmptyBoard() {
        System.out.println("Visualizzare il tavoliere vuoto con numerazione...");
        // Implementazione
    }

    private static void showBoardWithPieces() {
        System.out.println("Visualizzare il tavoliere con le pedine e la numerazione...");
        // Implementazione
    }

    private static void displayPossibleMoves() {
        System.out.println("Anteprime delle mosse possibili di una pedina...");
        // Implementazione
    }

    private static void abandonGame() {
        System.out.println("Abbandonare la partita...");
        // Implementazione
    }

    private static void closeGame() {
        System.out.println("Chiusura del gioco...");
        System.exit(0); 
    }
}