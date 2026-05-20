package Random;

import java.util.Scanner;

public class medalha {

	public static void main(String[] args) {
		int metro ;
		Scanner ler = new Scanner (System.in);
		System.out.println("informe a distancia: ");
		metro = ler.nextInt();
		if (metro< 150) {
			System.out.println("ouro");
		}
		else if (metro > 100) {
			System.out.println("prata");
			
		}
		else if (metro > 50) {
			System.out.println("bronze");
		}
		else {
			System.out.println("sem medalha");
		}
	}
}
