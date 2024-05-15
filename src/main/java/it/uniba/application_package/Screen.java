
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
				ScreenException.verificareNome(nome);
				inputValido=true;
			} catch (ScreenException e) {
				System.out.println(e.getMessage());
			}
		}

		stdin.close();
		return nome;
	}

	public static void inviareMessaggio(String msg) {
		System.out.println(msg);
	}

	public static boolean chiediereConferma(String string) {
		String esito=new String();
		Scanner stdin= new Scanner(System.in);
		boolean inputValido=false;
		System.out.println("digitare 1 per confermare, 0 altrimenti");
		while(!inputValido) {
			try {
				esito=stdin.next();
				ScreenException.verificareIntero(esito);
				inputValido=true;
				stdin.close();
			} catch (ScreenException e) {
				System.out.println(e.getMessage());
			}
		}
		if(Integer.parseInt(esito)==1) 
			return true;
		else
			return false;


	}

	public static void gioco_finito(Partita partita) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'gioco_finito'");
	}

}