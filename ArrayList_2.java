package Atividades;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayList_2 {

	public static void main(String[] args) {
		        ArrayList<Integer> numeros = new ArrayList<>();
		        Scanner ler = new Scanner(System.in);

		        System.out.println("Digite 10 números inteiros:");

		        for (int i = 0; i < 10; i++) {
		            int numero = ler.nextInt(); // 
		            numeros.add(numero);
		        }

		        System.out.println("Números digitados: " + numeros);

		        System.out.print("Números pares:" );
		        for (int valor : numeros) {
		            if (valor % 2 == 0) {
		                System.out.print(valor + " ");
		            }
		        }

		        ler.close();
		    }
		

}

