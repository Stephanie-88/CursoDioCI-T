package exerciciosfundamentosjava.exercicio3;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);

        System.out.println("Digite o lado do retangulo:");
        double lado = tc.nextDouble();
        System.out.println("Digite a altura do retangulo:");
        double altura = tc.nextDouble();

        Retangulo retangulo = new Retangulo(lado, altura);
        double area = retangulo.areaRetangulo();

        System.out.printf("A area do retangulo e: %.2f",area);
    }
}
