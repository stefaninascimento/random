package Random;

import java.util.Scanner;

public class Gerações {

	public static void main(String[] args) {
		java.util.Scanner ler = new Scanner (System.in);
		
		System.out.println("Digite o ano de nascimento");
		int anoNascimento = ler.nextInt();
		
		String geracao = " ";
		
		if (anoNascimento >= 1946 && anoNascimento <= 1964) {
            geracao = "Baby Boomers";
            
		} else if (anoNascimento >= 1965 && anoNascimento <= 1980) {
            geracao = "Geração X";
        } else if (anoNascimento >= 1981 && anoNascimento <= 1996) {
            geracao = "Millennials ou Geração Y";
        } else if (anoNascimento >= 1997 && anoNascimento <= 2010) {
            geracao = "Geração Z";
        } else if (anoNascimento > 2010) {
            geracao = "Geração Alpha";
        } else {
            geracao = "Geração anterior aos Baby Boomers (ou ano inválido)";
        }

        System.out.println("Com base no ano de " + anoNascimento + ", você pertence à: " + geracao);

        ler.close();
		
	}
	
}
