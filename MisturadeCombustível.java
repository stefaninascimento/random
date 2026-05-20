package Random;

import java.security.DrbgParameters.NextBytes;
import java.util.Random;
import java.util.Scanner;

public class MisturadeCombustível {
	

	public static void main(String[] args) {
		 int valoragua;
		Scanner valor = new Scanner (System.in);
		
	System.out.println("informe o % da agua");
	
	valoragua = valor.nextInt();
	 if (valoragua< 20) {
		 System.out.println("O foguete vai explodir");
	 }
		 else if (valoragua >60) {
			 System.out.println("muito pesado");
			 
		 }
		 
		 else if (valoragua>50) {
			 System.out.println("aceitavel");
		 }
		 else if (valoragua>30) {
			 System.out.println("ideal");
	 }

		

	}

}
