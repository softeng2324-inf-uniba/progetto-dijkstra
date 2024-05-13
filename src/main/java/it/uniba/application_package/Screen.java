
//package it.uniba.application_package;

import java.util.Scanner;

public class Screen {

	public static  String inserireNome(){
		String nome=new String();
		Scanner stdin= new Scanner(System.in);
		boolean inputValido=false;
		while(!inputValido) {
			try {
				nome=stdin.next();
				ScreenException.verificareNome(stdin, nome);
				inputValido=true;
			} catch (ScreenException e) {
				System.out.println(e.getMessage());
			}
		}
		
		stdin.close();
		return nome;
	}
	public static boolean chiedi_conferma(String string) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'chiedi_conferma'");
	}

	public static void gioco_finito(Partita partita) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'gioco_finito'");
	}

}