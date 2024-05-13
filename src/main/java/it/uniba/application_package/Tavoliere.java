//package it.uniba.application_package;

public class Tavoliere {
    char[][] tavolo = new char[7][7];
    //TODO Tavoliere() 
    public void vuoto() {}
    public Giocatore identificaGiocatore(int i, int j) { return null; }
    public void posiziona(int i, int j, char pedina) {}
    public void qualiMosse(char pedina) {}

    protected void prepara_per_iniziare(){
        this.tavolo[0][0]= Giocatore.P_nera;
        this.tavolo[6][6]= Giocatore.P_nera;
        this.tavolo[0][6]= Giocatore.P_bianca;
        this.tavolo[6][0]= Giocatore.P_bianca;
    }
}