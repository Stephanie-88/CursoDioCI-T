package exerciciosestruturasdecontrole.exercicio2;

public class Pessoa {
    private double altura;
    private double peso;

    public Pessoa(){}

    public Pessoa(double altura, double peso){
        this.altura = altura;
        this.peso = peso;
    }

    public double getAltura(){
        return altura;
    }

    public void setAltura(double altura){
        this.altura = altura;
    }

    public double getPeso(){
        return peso;
    }

    public void setPeso(double peso){
        this.peso = peso;
    }

    public double imc(){
        return peso/(Math.pow(altura,2));
    }

    public String faixaImc(double imc){
          if(imc > 40 ) return "Obesidade Grau III (Morbida)";
          if(imc >=35 && imc <= 39.9) return "Obesidade Grau II (Severa)";
          if(imc >= 30 && imc<= 34.9) return "Obesidade Grau I";
          if(imc >= 25 && imc <= 29.9) return "Levemente acima do peso";
          if(imc >= 18.6 && imc <= 24.9) return "Peso ideal";
          else return "Abaixo do peso";
    }
}
