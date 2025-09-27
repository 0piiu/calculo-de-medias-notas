package project;

import java.util.Locale;
import java.util.Scanner;

import entities.Notas;

public class project {
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);	
			
			Notas notas = new Notas();
			
				System.out.print("ENTER WITH YOUR NAME: ");
				notas.name = sc.nextLine();
				
				System.out.println("ENTER WITH YOUR SCORE:");		
				double firstQuarter = notas.score = sc.nextDouble();
				double secondtQuarter = notas.score = sc.nextDouble();
				double thirdQuarter = notas.score = sc.nextDouble();
				
				double sumScore =  (firstQuarter + secondtQuarter + thirdQuarter); // SOMA DE AS NOTAS PARA, SER USADA NA FUNÇÃO, COMO PARAMETRO
				
				 result(sumScore);

				
		sc.close();
	
	}
	
	public static void result(double a) { // PARAMETRO A SER USADO PARA EXECUÇÃO DA FUNÇÃO
		 
		double b;
		
		b = 60;
		
		if (a > b) {
			System.out.println("FINAL GRADE = " +  a); // ESTRUTURA CONDICIONAL DENTRO DE UMA FUNÇÃO
			System.out.println("PASS");
		}
		else {
			System.out.println("FINAL GRADE = " +  a);
			System.out.println("FAILED");
			System.out.println("MISSING: " + (b - a) + " POINTS");
			
		}
		
	}
	
}
