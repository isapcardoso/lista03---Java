package pctExercicio04;

import java.util.Scanner;

public class exercicio04 {

    public static void main(String[] args) {

        Scanner receba = new Scanner(System.in);
        int prato, sobremesa, bebida;
        double cal = 0;

        System.out.println("1 - Vegetariano");
        System.out.println("2 - Peixe");
        System.out.println("3 - Frango");
        System.out.println("4 - Carne");
        System.out.println("Escolha seu prato");
        prato = receba.nextInt();

        System.out.println("1 - Abacaxi");
        System.out.println("2 - Sorvete diet");
        System.out.println("3 - Mousse diet");
        System.out.println("4 - Mousse chocolate");
        System.out.println("Escolha sua sobremesa");
        sobremesa = receba.nextInt();

        System.out.println("1 - Chá");
        System.out.println("2 - Suco de Laranja");
        System.out.println("3 - Suco de Melão");
        System.out.println("4 - Refrigerante diet");
        System.out.println("Escolha sua bebida");
        bebida = receba.nextInt();

        
        switch (prato) {
            case 1: cal += 180; break;
            case 2: cal += 230; break;
            case 3: cal += 250; break;
            case 4: cal += 350; break;
        }

        
        switch (sobremesa) {
            case 1: cal += 75; break;
            case 2: cal += 110; break;
            case 3: cal += 170; break;
            case 4: cal += 200; break;
        }

        
        switch (bebida) {
            case 1: cal += 20; break;
            case 2: cal += 70; break;
            case 3: cal += 100; break;
            case 4: cal += 65; break;
        }

        System.out.println("Total de calorias da refeição: " + cal);

        receba.close();
    }
}