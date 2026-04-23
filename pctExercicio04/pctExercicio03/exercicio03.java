package pctExercicio03;

import java.util.Scanner;

public class exercicio03 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double saldo;
        double credito;

        System.out.print("Digite o saldo médio: ");
        saldo = sc.nextDouble();

        if (saldo <= 500) {
            credito = 0;
        } else if (saldo <= 1000) {
            credito = saldo * 0.30;
        } else if (saldo <= 3000) {
            credito = saldo * 0.40;
        } else {
            credito = saldo * 0.50;
        }

        System.out.println("Saldo médio: " + saldo);
        System.out.println("Crédito: " + credito);

        sc.close();
    }
}
     