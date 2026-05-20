package Random;

import java.util.Scanner;

public class distancia {
	public static void main(String[] args) {
		int distancia;
		
		Scanner ler = new Scanner (System.in);
		System.out.println("informe o grau");
		distancia = ler.nextInt();
		ler.close();
		if (distancia <55) {
			System.out.println("boa distancia");
		}
		else if (distancia <= 35) {
System.out.println("distancia maxima");
}
		else {
			System.out.println("baixa distancia");
		}
	}}