package pacoteProdutos;

public class funcoesProduto {

    //atributos

    private String nome;
    private double preco;
    private int quantidade;
    
    //construtor
    //1- consrutor padrão, estoque zerado
    
    public funcoesProduto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = 0;
    }

    //2- construtor com estoque inicial
    public funcoesProduto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    //setter e getters

     public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }
   
    public void setquantidade(int quantidade) {
        if (quantidade > 0) {
            this.quantidade = quantidade;
        }
        else {
            System.out.println("Quantidade inválida. A quantidade deve ser maior que zero.");
        }
        return;
    }
}
   
