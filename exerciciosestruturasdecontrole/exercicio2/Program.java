package exerciciosestruturasdecontrole.exercicio2;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);

        System.out.println("Digite a altura:");
        double altura = tc.nextDouble();

        System.out.println("Digite o peso:");
        double peso = tc.nextDouble();

        Pessoa pessoa = new Pessoa(altura, peso);

        System.out.println(pessoa.faixaImc(pessoa.imc()));
    }
}
