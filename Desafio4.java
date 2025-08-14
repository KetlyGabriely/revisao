package listaRevisao;

import java.util.Random;

public class Desafio4 {
	public static void main(String[] args) {
		
		int vida = 100;
		Random random = new Random();
		
		System.out.println("Bem vindo à Aventura do Dragão!");
		System.out.println("Vida atual: " + vida);
		
		while (vida > 0) {
			int ataque = random.nextInt(16)+5;
			System.out.println("Cuidado! Ataque sofrido de " + ataque + " de dano.");
			
			vida -= ataque;
			if(vida < 0) {
				vida = 0;
			}
			
			System.out.println("Vida restante: " + vida);
		}
		
		System.out.println("Você morreu!");
	}

}
