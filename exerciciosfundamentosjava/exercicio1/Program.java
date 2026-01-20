package exerciciosfundamentosjava.exercicio1;
import java.util.Scanner;


public class Program {
    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = tc.nextLine();
        //tc.nextLine();
        System.out.println("Digite seu ano de nascimento: ");
        int ano = tc.nextInt();

        Pessoa pessoa = new Pessoa(nome, ano);

        int idade = pessoa.calculaIdade(ano);

        System.out.printf("Olá %s você tem %d anos\n\n",pessoa.getNome(), idade);

        tc.close();
    }
}
