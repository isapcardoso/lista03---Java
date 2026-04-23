package pctExercicio05;

import java.util.Scanner;

public class exercicio05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner receba = new Scanner(System.in);
		int option;
		
		
		
		System.out.println("Digite um numero de 1 a 7");
		
		int dia = receba.nextInt();
		
		switch(dia) {
		case 2:
		case 3:
		case 4:
		case 5:
		case 6:
			System.out.println("Dia útil");
		}
			
		switch(dia) {
		case 7:
		case 1: 
            System.out.println("Fim de semana");	
		}
           
            
		}
		


	}

