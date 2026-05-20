package Random;

import java.util.Random;

public class aula11demarço {
	
	public static void main(String[] args) {
		
		int num;
		
		Random aleatorio = new Random ();
		
		num = aleatorio.nextInt(30)+1;
		
		System.out.println(num);
	}

}
