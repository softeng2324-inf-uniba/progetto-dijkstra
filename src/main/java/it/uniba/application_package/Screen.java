

import java.io.Console;
import java.io.IOException;

public class Screen {
	private final Console con;

	public static void clear(){
        System.out.println("\033[2J\033[1;1H");
    }

	public static void printLines(String[] testo){
		for(String line : testo) {
			System.out.print(line);
		}
	}

	public Screen() throws IOException{
		this.con = System.console();
		if (con == null)
			throw new IOException("Console non disponibile");
	}

	private String aspetta_Input(String stringa_pre_input){
		String input = "";
		input = con.readLine(stringa_pre_input);
		return input;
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
                    if(carattere == 's'){
                        conferma = true;
                        input_valido = true;
                    }else if (carattere == 'n'){
                        conferma = false;
                        input_valido = true;
                    }else
                        throw new IOException();
                }
            }catch (Exception e){
                aspetta_Input("\n Input non riconosciuto, inserire solo 's' o 'n'. ");
            }
        }

		return conferma;
	}

	public String Input(String[] messaggio){
		do{
			Screen.printLines(messaggio);
			String input = aspetta_Input();
			boolean ok = true;
			try {
				input.length();
				input.toLowerCase();
			} catch (Exception e) {
				ok = false;	
			}

		}while(!ok);

		return input;
	}

}