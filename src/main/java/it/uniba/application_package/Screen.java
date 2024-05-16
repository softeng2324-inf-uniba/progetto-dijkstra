
import java.util.Scanner;

public class Screen {

	public static String inserireNome(Scanner stdin) {

		String nome = new String();
		boolean inputValido = false;
		while (!inputValido) {
			try {
				nome = stdin.next();
				ScreenException.verificareNome(nome);
				inputValido = true;
			} catch (ScreenException e) {
				System.out.println(e.getMessage());
			}
		}
		return nome;
	}

	public static void inviareMessaggio(String msg) {
		System.out.println(msg);
	}

	public static boolean chiediereConferma(String string,Scanner stdin) {
		String esito=new String();
		boolean inputValido=false;
		System.out.println("digitare 1 per confermare, 0 altrimenti");
		while(!inputValido) {
			esito=stdin.next();
			ScreenException.verificareIntero(esito);
			inputValido=true;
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