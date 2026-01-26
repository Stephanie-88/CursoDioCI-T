package exerciciosestruturasdecontrole.exercicio4;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);

        Divisao divisao = null;

        while(divisao == null){
            try {
                System.out.println("Digite o divisor:");
                int divisor = tc.nextInt();

                divisao = new Divisao(divisor);

            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
                System.out.println("Digite um novo divisor valido.\n");
            }
        }//repete a criação do objeto divisao até que um divisor válido seja criado/digitado

        while (true) { 

            System.out.println("Digite um dividendo:");
            int dividendo = tc.nextInt();

            try{
                divisao.setDividendo(dividendo);

                System.out.println("Valor da divisão: " + divisao.quociente());
                System.out.println("Resto da divisão: " + divisao.resto() + "\n");

            }catch(IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
                continue;
            }//valida se dividendo é menor que divisor, se sim o programa deve pedir um novo dividendo

            if(!divisao.deveContinuar()) break;//se o programa não cumpre a regra da divisão ele deve encerrar
        }

        /*Procedural
        while (true) {
            System.out.println("Digite um dividendo:");
            int dividendo = tc.nextInt();

            if(divisor > dividendo){
                System.out.println("Não é possivel dividir! Dividendo menor que o divisor.");
                continue;
            }

            int resto = dividendo % divisor;

            System.out.println("Valor da divisão: " + dividendo/divisor);
            System.out.println("Resto da divisão: " + dividendo%divisor + "\n");

            if(resto != 0) break;
        }*/

        System.out.println("Não é divisível, encerrando programa.\n");

        tc.close();
    }
}
