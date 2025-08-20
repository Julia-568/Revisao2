package RevisãoAula2;

import java.util.Scanner;

public class Desafio1 {
	
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Digite o total de XP do jogador: ");
		int xp = ler.nextInt();
		
		if (xp <= 100) {
			System.out.println("Nível = Noob");
		} else if (xp <= 500) {
			System.out.println("Nível = Aprendiz");
		} else if (xp <= 1000) {
			System.out.println("Nível = Pro");
		} else {
			System.out.println("Nível = Lendário");
		}
		ler.close();
	}
}
