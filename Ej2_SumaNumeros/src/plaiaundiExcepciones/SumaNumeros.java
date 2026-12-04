package plaiaundiExcepciones;

import java.util.*;

public class SumaNumeros {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Suma de números");
		System.out.println("Añade números");
		
		int entrada;
		int num = 0;
		int veces = 0;
		int total = 0;
		int noSumado = 0;
		
		while (veces <= 10) {
			
			entrada = sc.nextInt();
			
			try {
				entrada = num;
				total += num;
				veces++;
			} catch (InputMismatchException e) {
				System.out.println(entrada + " no se puede sumar");
				noSumado++;
				sc.nextLine();
			}
		}
		
		System.out.println("La suma total de números es: " + total);
		System.out.println("Número de parámetros no sumados: " + noSumado);
		
		sc.close();
	}

}
