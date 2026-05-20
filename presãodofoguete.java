package Random;

import java.util.Scanner;

public class presãodofoguete {
	
	public static void main(String[] args) {
		
		int pressao;
		
	Scanner ler = new Scanner (System.in) ;
	
	System.out.println("informe a pressão");
	pressao = ler.nextInt();
	
	if (pressao < 60) {
		System.out.println("fraca");
	}
	else if (pressao < 90) {
		System.out.println("ideal");
	}
	else if (pressao < 110) {
		System.out.println("alta");
	}
	else {
		System.out.println("vai explodir");
	}
		ler.close();
	}
}

