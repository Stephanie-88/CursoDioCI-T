package exerciciosfundamentosjava.exercicio3;

public class Retangulo {
    private double lado;
    private double altura;

    public Retangulo(){}

    public Retangulo(double lado, double altura) {
        this.lado = lado;
        this.altura = altura;
    }

    public double getLado() {
        return lado;
    }

    public double getAltura() {
        return altura;
    }

    public void setLado(double lado){
        this.lado = lado;
    }

    public void setAltura(double altura){
        this.altura = altura;
    }

    public double areaRetangulo() {
        return lado*altura;
    }
}
