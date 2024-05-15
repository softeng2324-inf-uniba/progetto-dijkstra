import java.util.Scanner;

public class ScreenException extends Exception {
	public ScreenException() {}
	public ScreenException(String msg) {
		super(msg);
	}
	public static void verificareNome(String nome) throws ScreenException {
		String regex ="[a-zA-Z]+[0-9]*$";
		if(!nome.matches(regex))
			throw new ScreenException("nome non valido");
	}
	public static void verificareIntero(String n) throws ScreenException {
		String regex="[0-1]";
		if(!n.matches(regex))
			throw new ScreenException("scelta non valida");
	}

}
