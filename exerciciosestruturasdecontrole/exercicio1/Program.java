package exerciciosestruturasdecontrole.exercicio1;

import java.util.Scanner;

public class Program {
    public static void main(String[] args){

        Scanner tc = new Scanner(System.in);

        System.out.println("Digite o valor da tabuada que quer imprimir:");
        int num = tc.nextInt();

        for(int i = 1;i<=10;i++){
            System.out.printf("%d X %d = %d\n",num,i,num*i);
        }
    }
}
