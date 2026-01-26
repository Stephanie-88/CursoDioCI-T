package exerciciosestruturasdecontrole.exercicio3;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);
        Sequencia sequencia = null;
        
        while(sequencia == null){
            try{
                System.out.println("Digite o primeiro numro:");
                int inicio = tc.nextInt();

                System.out.println("Digite o segundo numero:");
                int fim = tc.nextInt();

                sequencia = new Sequencia(inicio, fim);

            }catch(IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
                System.out.println("Digite novamente:\n");
            }
        }

        while(true) {
            try {
                System.out.println("A sequencia deve ser 'par' ou 'impar'?");
                String tipo = tc.next();

                sequencia.setTipo(tipo);
                break; //se sair do laco deu certo
                
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
                System.out.println("Digite novamente:\n");
            }
        }

        sequencia.geraSequencia();
    }
}
