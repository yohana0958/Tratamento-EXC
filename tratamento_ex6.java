package Atividades;
import java.util.Scanner;
public class tratamento_ex6 {
	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		int a[] = new int[2];
		int b[] = new int[2];
		int c[] = new int[4];

		// Ler vetor A
		for(int i=0; i<2; i++) {
			System.out.print("Informe o "  + "valor do vetor A: ");
			a[i] = ler.nextInt();
		}

		// Ler vetor B
		for(int i=0; i<2; i++) {
			System.out.print("Informe o "  + "valor do vetor B: ");
			b[i] = ler.nextInt();
		}

		// Juntar vetores A e B no vetor C
		for(int i=0; i < 2; i++) {
			c[i] = a[i];
			c[i + 2] = b[i];
		}

		// Mostrar vetor C
		System.out.println("Vetor C (junção de A e B):");
		for (int i=0; i<4; i++) {
			System.out.println("Posição " + i + ": " + c[i]);
		}

		ler.close();
	}
}

