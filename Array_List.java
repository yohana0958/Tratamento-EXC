package Atividades;

import java.util.ArrayList;
import java.util.Scanner;

public class Array_List {

	public static void main(String[] args) {
		 ArrayList<Integer> numeros = new ArrayList<>();
	        Scanner ler = new Scanner (System.in) ;

	        
	        for (int i = 0; i < 10; i++) {
	            int numero = ler.nextInt(10); 
	            numeros.add(numero);
	        }

	        System.out.println("Números gerados: " + numeros);

	        int soma = 0;
	        for (int valor : numeros) {
	            soma += valor;
	        }

	        System.out.println("Soma dos números: " + soma);
	    }
	


	}


