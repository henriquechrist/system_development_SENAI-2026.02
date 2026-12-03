package sistemas;
public class Produtos {

private String nome;
private double preco;
private int quantidade;

public Produtos(String nome, double preco, int quantidade) {
    this.nome = nome;
    this.preco = preco;
    this.quantidade = quantidade;
   
}

public String getNome() {
    return nome;
}


public double getPreco() {
    return preco;
}


public int getQuantidade() {
    return quantidade;
}

public void exibirProduto() {
    System.out.println("Nome: " + nome);
    System.out.println("Preço: " + preco);
    System.out.println("Quantidade: " + quantidade);

    return;

}

public static int buscarNome(Produtos[] produtos, String nome) {
    for (int i = 0; i < produtos.length; i++) {
        if (produtos[i] != null && produtos[i].getNome().equals(nome)) {
            return i;
        }
    }
    return -1;
}
}
