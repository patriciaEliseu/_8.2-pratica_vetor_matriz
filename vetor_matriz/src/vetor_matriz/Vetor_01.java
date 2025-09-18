package vetor_matriz;


import java.util.Scanner;

public class Vetor_01 {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		int numeros_vetor[] = {2, 5, 1, 3, 4, 9, 7, 8, 10, 6};
		
		
		System.out.println("Digite o numero que você deseja encontrar: ");
		int numeros_busca = leia.nextInt();
		
		boolean encontrado = false;
		for(int indice = 0; indice < numeros_vetor.length ; indice ++) {
			if(numeros_vetor[indice] == numeros_busca) {
				System.out.printf("O numero %d está localizado na posição [%d]", numeros_busca, indice);
				encontrado = true;
			}
		}
		
		if(!encontrado) {
			System.out.println("Não foi encontrado!");
		}
		
		leia.close();
	}

}
