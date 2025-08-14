package listaRevisao;

import java.util.Scanner;

public class Desafio1 {
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Informe o total de XP do jogador: ");
		int xp = ler.nextInt();
		
		ler.close();
		
		if (xp > 1000) {
			System.out.println("Jogador Lendário");
		}
		else if (xp > 500) {
			System.out.println("Jogador Pro");
		}
		else if (xp > 100) {
			System.out.println("Jogador Aprendiz");
		}
		else {
			System.out.println("Jogador Noob");
		}
	}

}
