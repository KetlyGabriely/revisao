package listaRevisao;

import java.util.Scanner;

public class Desafio3 {
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Seja bem-vindo ao Chat Bot do Amor!");
		System.out.println("Você é legal? (sim/não)");
		String resposta = ler.next();
		
		ler.close();
		
		if (resposta.equals("sim")) {
			System.out.println("Você merece um bombom!");
		}
		else if (resposta.equals("não")) {
			System.out.println("Todo mundo tem seus dias.");
		}
		else {
			System.out.println("Desculpe, só entendo sim ou não.");
		}
	}

}
