package Atividades;

import java.util.Scanner;

public class tratamento_ex5 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int fat = 1, num;
		System.out.print("Informe o Fatorial: ");
		num = ler.nextInt();
		if (num < 0)
			System.out.print(" Nao existe fatorial de numero negativo!");
		System.exit(0);
		for (int i = 1; i <= num; i++) {
			fat *= i;

			System.out.println("O fatorial de " + num + " e :" + fat);
			ler.close();

		}

	}
}