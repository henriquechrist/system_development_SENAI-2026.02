package sistema;
public class funcLivros {

private String nome;
private double preco;

public funcLivros(String nome, double preco) {
    this.nome = nome;
    this.preco = preco;

}

public String getNome() {
    return nome;
}

public double getPreco() {
    return preco;
}
}