package exerciciosfundamentosjava.exercicio2;

public class Quadrado {
    private double lado;

    public Quadrado(){}

    public Quadrado(double lado) {
        this.lado = lado;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado){
        this.lado = lado;
    }

    public double area() {
        return Math.pow(lado,2);
    }
}
