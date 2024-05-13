//package it.uniba.application_package;

public class Partita {
    int turno;
    boolean iniziata;
    boolean finita;
    int index_vincitore;
    Giocatore[] giocatori;
    Tavoliere tavolo;
    
    public static Partita gioca() {
        Partita p = new Partita();
        p.giocatori[0]=new Giocatore(Screen.inserireNome(),Giocatore.P_bianca);
        p.giocatori[1]=new Giocatore(Screen.inserireNome(),Giocatore.P_nera);
        p.iniziata= true;
        //mostrare il tavoliere vuoto con le pedine in posizione iniziale, non è vuoto(),non è tavoliere()
        return p;
    }

    //costruttori
    public Partita(){
        turno=0;//turno della pedina nera,1 altrimenti
        iniziata=false;
        finita = false;
        giocatori = new Giocatore[2];
        tavolo=new Tavoliere();
    }

    //metodi richiedi da specifica
    public void help() {}
    public void abbandona() {
        if(Screen.chiedi_conferma("Sei sicuro di volere abbandonare?")){
            this.set_finita();
            if(turno == 1)
                this.index_vincitore = 0;   
            else
                this.index_vincitore = 1;
            Screen.gioco_finito(this);
        }
    }
    public void qualiMosse() {}
    public void tavoliere() {}

    //metodi privati 
    private void set_finita(){
        this.finita = true;
    }

    private boolean is_finita(){
        return this.finita;
    }

    private int get_nPedineGiocatore(Giocatore g){
        int pedine = 0;
        //da implementare
        return pedine;
    }

    private int get_vincitore() throws Exception{
        int i_vincitore;
        
        int pedine_g1 = get_nPedineGiocatore(this.giocatori[0]),
        pedine_g2 = get_nPedineGiocatore(this.giocatori[1]);
            
        if(pedine_g1 > pedine_g2)
            i_vincitore = 0;
        else if(pedine_g1 < pedine_g2)
            i_vincitore = 1;
        else
            throw new Exception("pareggio");
            //da implementare pareggio exception;
        

        this.index_vincitore = i_vincitore;
        return i_vincitore;
    }
    
    //metodi di stampa informazioni
    public String get_status_finale(Giocatore vincitore){
        String report = "";
        if(is_finita()){
            try {
                int v = get_vincitore();
                String nome = giocatori[v].get_nome();
                report = "Il giocatore " + nome + " ha vinto";
            } catch (Exception e) {
                report = "La partita è finita in pareggio";
            }
        }

        return report;
    }

}