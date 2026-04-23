package pctExercicio02;

import java.util.Scanner;

public class exercicio02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner receba = new Scanner(System.in);
	        
	     System.out.println("Digite seu peso");
	     double peso = receba.nextInt();
	     System.out.println("Digite sua altura(cm)");
	     double altura = receba.nextInt();

	    if ((peso/altura * altura) < 18.5) {
	    	System.out.println("Abaixo do peso");
	    } else if ((peso/altura * altura) > 18.4) {
		    System.out.println("Normal");
	    } else if ((peso/altura * altura) > 25) {
		    System.out.println("Sobrepeso");
	    } else if ((peso/altura * altura) > 30) {
		    System.out.println("Obesidade");
        } else if ((peso/altura * altura) > 40) { 
		    System.out.println("Obesidade Mórbida");
	    
	    	
	    	
	    }
	}

}
