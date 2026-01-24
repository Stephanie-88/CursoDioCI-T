package exerciciosfundamentosjava.exercicio4;

import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);

        System.out.println("Digite a idade da pessoa 1:");
        int idade = tc.nextInt();
        Pessoa p1 = new Pessoa(idade);

        System.out.println("Digite a idade da pessoa 2:");
        idade = tc.nextInt();
        Pessoa p2 = new Pessoa(idade);

        PessoaService calc = new PessoaService();
        int diferenca = calc.calculaDiferencaIdade(p1, p2);

        System.out.printf("A diferenca de idade entre elas e: %d",diferenca);
    }
    
}
