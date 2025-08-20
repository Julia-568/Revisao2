package RevisãoAula2;

import java.util.Scanner;

public class Desafio6 {
	
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		
		int pontuacao = 0;
		
		System.out.println("Bem vindo ao QuizNerd!");
		
		System.out.println("Primeira questão: Qual é o nome verdadeiro do mestre Jedi conhecido como “Obi-Wan Kenobi”?");
		System.out.println("Alternativas:"
				+ "(1) Ben Kenobi"
				+ "(2) Obi-Wan Kenobi"
				+ "(3) Owen Lars"
				+ "(4) Qui-Gon Jinn");
		int escolha1 = ler.nextInt();
		
		if (escolha1 == 1) {
			System.out.println("Resposta correta!");
			pontuacao++;
		} else {
			System.out.println("Resposta incorreta!");
		}
		
		System.out.println("Segunda questão: Em qual episódio da saga Darth Vader revela a Luke Skywalker: “Eu sou seu pai”?");
		System.out.println("Alternativas:"
				+ "(1) Episódio IV – Uma Nova Esperança"
				+ "(2) Episódio V – O Império Contra-Ataca"
				+ "(3) Episódio VI – O Retorno de Jedi"
				+ "(4) Episódio III – A Vingança dos Sith");
		int escolha2 = ler.nextInt();
		
		if (escolha2 == 2) {
			System.out.println("Resposta correta!");
			pontuacao++;
		} else {
			System.out.println("Resposta incorreta!");
		}
		
		System.out.println("Terceira questão: Qual é a raça e o planeta natal de Yoda (de acordo com os filmes e séries oficiais até hoje)??");
		System.out.println("Alternativas:"
				+ "(1) Desconhecidos – nunca revelados"
				+ "(2) Humano – Naboo"
				+ "(3) Mestre Ancião – Coruscant"
				+ "(4) Jedi Verde – Dagobah");
		int escolha3 = ler.nextInt();
		
		if (escolha3 == 1) {
			System.out.println("Resposta correta!");
			pontuacao++;
		} else {
			System.out.println("Resposta incorreta!");
		}
		
		System.out.println("A sua pontuação final é: " + pontuacao);
		
		ler.close();
	}

}
