package main.java.it.uniba.app;

public class MainLambda {
    public static void main(String[] args) {
        // Implementazione della classe con Lambda expression
        Mossa mossaLambda = () -> System.out.println("Esecuzione della mossa con Lambda");
        mossaLambda.esegui();
    }
}