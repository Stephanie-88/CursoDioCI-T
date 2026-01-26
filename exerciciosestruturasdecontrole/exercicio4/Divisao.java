package exerciciosestruturasdecontrole.exercicio4;

public class Divisao {
    private final int DIVISOR;
    private int dividendo;

    public Divisao(int divisor){
        if (divisor <= 0) {
            throw new IllegalArgumentException("Divisor deve ser maior que zero!");
            }
        this.DIVISOR = divisor;
    }//validação para impedir um divisor menor ou igual a 0

    public int getDivisor() {
        return DIVISOR;
    }

    public int getDividendo() {
        return dividendo;
    }

    public void setDividendo(int dividendo) {
        if(dividendo < DIVISOR) {
            throw new IllegalArgumentException ("Não é possivel dividir! Dividendo menor que o divisor.");
        }
        this.dividendo = dividendo;
    }//validação para impedir um dividendo menor que o divisor

    public int quociente() {
        return dividendo / DIVISOR;
    }

    public int resto() {
        return dividendo % DIVISOR;
    }

    public boolean deveContinuar() {
        return resto() == 0;
    }//de acordo com as regras de responsabilidade, a classe Divisao é quem deve saber a regra que permite o programa continuar. A classe Program não deve saber a regra, apenas pegar a informação. "Tell, don't ask"

}
