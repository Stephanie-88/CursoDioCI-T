
public class Teste {
    public static void main(String[] args) {
        var value1 = 1;
        var binary1 = Integer.toBinaryString(value1);
        System.out.printf("Primeiro número da operação %s (representação binária %s)\n", value1, binary1);
        
        var value2 = 2;
        var binary2 = Integer.toBinaryString(value2);
        System.out.printf("Segundo número da operação %s (representação binária %s)\n", value2, binary2);
        
        var result = value1 << value2;
        var binaryResult = Integer.toBinaryString(result);

        System.out.printf("%s << %s = %s (representação binária %s)\n", value1, value2, result, binaryResult);

        /*
         | operador ou bit a bit
         & operador e bit a bit
         ^ operador xor bit a bit
         ~ operador complemente bit a bit (ele nega todos os bits da representação binária de um único numero criando um outro número, geralmente um número positivo vira um negativo e vice versa)
         << operador left shift, joga os bits pra esquerda descartando os bits a extrema esquerda conforme o que foi deslocado, aumenta zeros a direita ao fazer isso conforme os bits deslocados
         >> operador right shift, joga os bits pra direita fazendo o mesmo processo do left shift, porém preserva o sinal caso seja negativo ele completa com 1 a esquerda, caso positivo com 0
         >>> operador unsigned right shift, funciona exatamente igual ao left shift ignorando o sinal, porém deslocando os bits para a direita e completando com 0 a esquerda
         */
    }
}