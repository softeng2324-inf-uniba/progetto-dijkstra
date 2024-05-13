import java.util.Scanner;

public class ScreenException extends Exception {
	public ScreenException() {}
	public ScreenException(String msg) {
		super(msg);
	}
	public static void verificareNome(Scanner input,String nome) throws ScreenException {
		if(input.hasNextDouble()) 
			throw new ScreenException("nome non valido");
	}
	
}
