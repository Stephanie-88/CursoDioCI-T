package exerciciosfundamentosjava.exercicio2;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);

        System.out.println("Digite o valor do lado do quadrado:");
        double lado = tc.nextDouble();

        Quadrado quadrado = new Quadrado(lado);
        double area = quadrado.area();
        System.out.printf("A area do quadrado e: %.2f metros quadrados", area);
    }
}
