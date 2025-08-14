package listaRevisao;

import java.util.Random;

public class Desafio5 {
	public static void main(String[] args) {
		
		Random random = new Random();
		int dado;
		int tentativas = 0;
		
		do {
			dado = random.nextInt(6)+1;
			tentativas ++;
			
			System.out.println(dado);
			
		} while (dado != 6);
		
		System.out.println("Nº de tentativas: " + tentativas);
	}

}
