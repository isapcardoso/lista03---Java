package pctExercicio08;

import java.util.Scanner;

public class exercicio08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Scanner receba = new Scanner(System.in);
		 String usuario, senha;
		 
		 System.out.println("Digite o usuário");
		 usuario = receba.nextLine();
		 
		 System.out.println("Digite a senha");
		 senha = receba.nextLine();
		 
		 if (usuario.equals("admin") && senha.equals("123")) {
			 System.out.println("Acesso permitido");
			 
		 } else {
			 System.out.println("Acesso negado");
		 }
	}

}
