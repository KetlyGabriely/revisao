package listaRevisao;

import java.util.Scanner;

public class Desafio2 {
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		
		int robo1 = 0;
		int robo2 = 0;
		int empate = 0;
		
		System.out.println("Seja bem-vindo à Batalha dos Robôs!");
		
		System.out.println("Informe a força do robô 1 (1 a 100): ");
		int forca1 = ler.nextInt();
		System.out.println("Informe a força do robô 2 (1 a 100): ");
		int forca2 = ler.nextInt();
		
		ler.close();
		
		for (int i = 1; i < 6; i++) {
			System.out.println("Rodada " + i + ": ");
			
			System.out.println();
		
			if (forca1 > forca2) {
				System.out.println("Robô 1 venceu a rodada!");
				robo1++;
			}
			else if (forca1 < forca2) {
				System.out.println("Robô 2 venceu a rodada!");
				robo2++;
			}
			else {
				empate++;
				System.out.println("A rodada empatou!");
			}
		}
		
		System.out.println("Robo 1: " + robo1 + " vitórias");
		System.out.println("Robo 2: " + robo2 + " vitórias");
		System.out.println("Empate: " + empate);
		
		
	}

}
