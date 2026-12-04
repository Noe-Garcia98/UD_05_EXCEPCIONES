package plaiaundiExcepciones;

import java.util.*;

public class ParteZero {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		try {
			
			System.out.println("División");
			System.out.println("Introduce un numero entero para dividir");
			
			int entrada = sc.nextInt();
			int num1 = entrada;
			
			System.out.println("Introduce un segundo numero para dividir");
			
			entrada = sc.nextInt();
			int num2 = entrada;
			
			int resultado = num1/num2;
			System.out.println(resultado);
		} catch (ArithmeticException errDivision) {
			System.out.println("Error:  No podemos dividir un número por cero");
			sc.nextLine();
		} catch (InputMismatchException errLetra) {
			System.out.println("Error:  Debes insertar un número");
			sc.nextLine();
		}
		sc.close();
	}
}

