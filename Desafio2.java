package RevisãoAula2;

import java.util.Scanner;

public class Desafio2 {
	
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Informe a força do seu robô 1 (1-100): ");
		int forcaRobo1 = ler.nextInt();
		
		System.out.println("Informe a força do seu robô 2 (1-100): ");
		int forcaRobo2 = ler.nextInt();
		
		int placarRobo1 = 0;
		int placarRobo2 = 0;
		
		for (int i = 1; i <= 5; i++) {
			System.out.println("Rodada " + i + ": ");
			if (forcaRobo1 > forcaRobo2) {
				System.out.println("Robo 1 vence!");
				placarRobo1++;
			} else if (forcaRobo2 > forcaRobo1) {
				System.out.println("Robo 2 vence!");
				placarRobo2++;
			} else {
				System.out.println("Empate!");
			}
		}
		
		System.out.println("Placra Final :");
		System.out.println("Placar Robo 1: " + placarRobo1);
		System.out.println("Placar Robo 2: " + placarRobo2);
		
		ler.close();
		
	}

}
