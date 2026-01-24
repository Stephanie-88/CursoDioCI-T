package exerciciosfundamentosjava.exercicio4;

public class PessoaService {

   // public PessoaService(){} nao preciso escrever o metodo.

    public int calculaDiferencaIdade(Pessoa p1, Pessoa p2){
        return Math.abs(p1.getIdade() - p2.getIdade());
    }
}
