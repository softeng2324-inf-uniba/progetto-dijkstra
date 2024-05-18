package it.uniba.application_package;

public class Giocatore {
    String nome;
    char pedina;
    int numeroPedine;
    
    static public final char P_bianca = '○'; //cerchio bianco
    static public final char P_nera = '●'; //cerchio nero
    
    static public Giocatore[] get_players(){
        Giocatore[] players = new Giocatore[2];
        players[0] = new Giocatore("Player_1", P_nera);
        players[1] = new Giocatore("Player_2", P_bianca);
        
        return players;
    }
    public int getnumPedine() {
        return this.numeroPedine;
    }
    static public boolean is_giocatore(Giocatore g, char pedina){
        if(g.pedina == pedina)
            return true;
        else
            return false;
    }
    
    public Giocatore(String nome, char pedina){
        this.nome=new String(nome);
        this.pedina = pedina;
        numeroPedine=2;
    }

    public String get_nome(){
        return this.nome;
    }
    public String toString() {
        String str=new String();
        return str+=nome;
    }

}