package it.uniba.application_package;

import java.io.Console;
import java.io.IOException;
import java.util.List;

public final class Screen {
	private final Console con;

	public static void clear(){
            System.out.println("\033[2J\033[1;1H");
        }
        
	public static void printLines(List<String> messaggio){
		for(String line : messaggio) {
			System.out.println(line);
		}
	}

	public Screen() throws IOException {
            con = System.console(); 
            if(con == null)  
                throw new IOException("Nessuna console disponibile");
        }
        
        private String aspetta_Input(String stringa_pre_input){
		String input = "";
		con.flush();
		input = con.readLine(stringa_pre_input);
		return input;
	}

	public void richiedi_invio(List<String> message){
		Screen.printLines(message);
		con.printf("\nPremi Invio per continuare.");
		con.readPassword();
	}
	
	public boolean chiedi_conferma(List<String> message) {
            boolean input_valido = false,
		conferma = false;
		String input = "";
        char carattere;
        while(!input_valido){
			clear();
			printLines(message);
			input = aspetta_Input("\nSei sicuro di volere continuare? (s/n)\n");
            try{
                if (!input.isEmpty()) { 
                    input = input.toLowerCase();
                    carattere = input.charAt(0);
                    switch (carattere) {
                        case 's':
                            conferma = true;
                            input_valido = true;
                            break;
                        case 'n':
                            conferma = false;
                            input_valido = true;
                            break;
                        default:
                            throw new IOException();
                    }
                }
            }catch (IOException e){
                aspetta_Input("\n Input non riconosciuto, inserire solo 's' o 'n'. ");
            }
        }
		clear();
        return conferma;
	}

	public String Input(List<String> messaggio) throws IOException{
		boolean ok = true;
		String input = "";
		Screen.printLines(messaggio);
		input = this.aspetta_Input("");
		
		try {
			input.length();
			input.toLowerCase();
		} catch (Exception e) {
			throw new IOException("Don't fuck with my program");	
		}
		
		return input;
	}

	public static void gioco_finito(Partita partita) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'gioco_finito'");
	}
        
}