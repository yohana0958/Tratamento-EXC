package Atividades;

import java.util.Scanner;

public class tratamento_ex4 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("Escolha um numero entre 1 a 3: ");
		int numero = ler.nextInt();
		switch (numero) {
		case 1:
			System.out.println("O numero escolhido foi: 1.");
			break;
		case 2:
			System.out.println("O numero escolhido foi: 2.");

			break;
		case 3:
			System.out.println("O numero escolhido foi: 3.");
			break;
		default:
			System.out.println("O número escolhido e invalido! Digite um numero entre 1 a 3.");

			ler.close();

		}

	}
}
