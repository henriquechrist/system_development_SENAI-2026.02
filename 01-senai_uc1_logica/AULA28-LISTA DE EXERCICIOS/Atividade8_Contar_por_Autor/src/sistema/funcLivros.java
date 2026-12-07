package sistema;
public class funcLivros {

private String nome;
private double preco;
private String autor;


public funcLivros(String nome, double preco, String autor) {
    this.nome = nome;
    this.preco = preco;
    this.autor = autor;

}


public boolean buscarAutor(String autor) {
    return this.autor.equals(autor);
}

public String getNome() {
    return nome;
}

public double getPreco() {
    return preco;
}

public String getAutor() {
    return autor;
}
}