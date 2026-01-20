package exerciciosfundamentosjava.exercicio1;

import java.time.Year;

public class Pessoa {
    private String nome;
    private int ano;

    public Pessoa(String nome, int ano) {
        this.nome = nome;
        this.ano = ano;
    }

    public Pessoa(){}

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public int getAno(){
        return ano;
    }

    public void setAno(int ano){
        this.ano = ano;
    }

    public int calculaIdade(int ano){
        int anoAtual = Year.now().getValue();
        return anoAtual - ano;
    }
}
