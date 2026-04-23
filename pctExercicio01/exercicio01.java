package pctExercicio01;

import java.util.Scanner;

public class exercicio01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner receba = new Scanner(System.in);
        
        System.out.println("Digite um número");
        int num = receba.nextInt();
		
        if (num % 10 == 0) {
        	System.out.println("Seu número é divisível por 10");
        if (num % 5 == 0) 
            System.out.println("Seu número é divisível por 5");
        if (num % 2 == 0) 
             System.out.println("Seu número é divisível por 2");
       
        }
        else {
        	System.out.println("Seu número não é divisível por 2, 10 e 5");
        }

	}

}
