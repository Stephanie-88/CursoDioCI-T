package exerciciosestruturasdecontrole.exercicio3;

public class Sequencia {
    private int inicio;
    private int fim;
    private String tipo;

    public Sequencia(){}

    public Sequencia(int inicio, int fim) {
        if(fim <= inicio) {
            throw new IllegalArgumentException("O segundo numero deve ser maior que o primeiro");
        }
        this.inicio = inicio;
        this.fim = fim;
    }

    public int getInicio(){
        return inicio;
    }

    public int getFim(){
        return fim;
    }

    public String getTipo(){
        return tipo;
    }

    public void setInicio(int inicio){
        this.inicio = inicio;
    }

    public void setFim(int fim){
        this.fim = fim;
    }

    public void setTipo(String tipo){
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo não pode ser nulo");
        }

        tipo = tipo.toLowerCase();
       
        if("par".equals(tipo) || "impar".equals(tipo)) {
            this.tipo = tipo;
        }else {
            throw new IllegalArgumentException("Voce deve digitar a palavra 'par' ou a palavra 'impar'");
        }
        
    }

    public void geraSequencia(){
        for(int i = fim;i >= inicio; i--){
            if("par".equals(tipo) && i % 2 == 0) {
                System.out.println(i);
            }

            if("impar".equals(tipo) && i % 2 != 0){
                System.out.println(i);
            }
        }
    }


}
