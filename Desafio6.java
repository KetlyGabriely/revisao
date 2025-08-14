package listaRevisao;

import java.util.Scanner;

public class Desafio6 {
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		int pontuacao = 0;
		
		System.out.println("Seja bem-vindo ao Quiz Nerd!");
		System.out.println();
		
		System.out.println("Pergunta 1: Em Attack on Titan, qual é o verdadeiro nome da Titã Fêmea?");
		System.out.println("a) Mikasa Ackerman "
				+ "b) Annie Leonhart "
				+ "c) Historia Reiss "
				+ "d) Sasha Blouse");
		String resposta1 = ler.next();
		if (resposta1.equals("b")) {
			pontuacao ++;
			System.out.println("Resposta Correta!");
		} else {
			System.out.println("Errado!");
		}
		
		System.out.println();
		
		System.out.println("Pergunta 2: Em Minecraft, qual é o nome da dimensão onde vive o Ender Dragon?");
		System.out.println("a) Nether "
				+ "b) The End "
				+ "c) Void "
				+ "d) Overworld");
		String resposta2 = ler.next();
		if (resposta2.equals("b")) {
			pontuacao ++;
			System.out.println("Resposta Correta!");
		} else {
			System.out.println("Errado!");
		}
		
		System.out.println();
		
		System.out.println("Pergunta 3: Em Stranger Things, qual é o nome do mundo paralelo habitado por criaturas como o Demogorgon?");
		System.out.println("a) Mundo Invertido"
				+ " b) Dimensão Sombria "
				+ " c) Terra das Sombras "
				+ " d) Vale Invertido");
		String resposta3 = ler.next();
		if (resposta3.equals("a")) {
			pontuacao ++;System.out.println("Resposta Correta!");
		} else {
			System.out.println("Errado!");
		}
		
		ler.close();
		
		System.out.println("Pontuação Final: " + pontuacao);
		
	}

}
