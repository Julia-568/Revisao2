package RevisãoAula2;

import java.util.Scanner;

public class Desafio3 {
	
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Bem-Vindo ao Chat Bot do Amor!");
		System.out.println("Apenas responda sim ou nao (sem acento)");
		System.out.println("Você é legal? ");
		String resposta = ler.next();
		ler.close();
		
		
		if (resposta.equals("sim")) {
			System.out.println("Você merece um bombom ❤️");
		} else if (resposta.equals("nao")) {
			System.out.println("Todo mundo tem seus dias");
		} else {
			System.out.println("Perdão! Eu não entendi a sua resposta");
		}
		
	}

}
