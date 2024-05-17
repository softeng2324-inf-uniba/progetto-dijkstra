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
			System.out.print(line);
		}
	}

	public Screen() throws IOException {
            con = System.console(); 
            if(con == null)  
                throw new IOException("Nessuna console disponibile");
        }
        
        private String aspetta_Input(String stringa_pre_input){
		String input = "";
		input = con.readLine(stringa_pre_input);
		return input;
	}

	public void richiedi_invio(){
		con.printf("\nPremi Invio per continuare.");
		con.readPassword();
	}
	
	public boolean chiedi_conferma(String contesto_conferma) {
            boolean input_valido = false,
		conferma = false;
		String input = "";
            char carattere;

            while(!input_valido){
    		clear();
		input = aspetta_Input(contesto_conferma + "(s/n):\n");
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
            return conferma;
	}

	public String Input(List<String> messaggio){
		boolean ok = true;
		String input = "";
		do{
			Screen.printLines(messaggio);
			input = this.aspetta_Input("");
			try {
				input.length();
				input.toLowerCase();
			} catch (Exception e) {
				ok = false;	
			}

		}while(!ok);

		return input;
	}

	public static void gioco_finito(Partita partita) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'gioco_finito'");
	}
        
}