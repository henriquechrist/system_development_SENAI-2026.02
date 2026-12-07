package sistema;
public class mainLivros {
    public static void main(String[] args) throws Exception {
       
        funcLivros[] livros = new funcLivros[5];
        livros[0] = new funcLivros("Livro A", 29.90);
        livros[1] = new funcLivros("Livro B", 39.90);
        livros[2] = new funcLivros("Livro C", 49.90);
        livros[3] = new funcLivros("Livro D", 59.90);
        livros[4] = new funcLivros("Livro E", 69.90);

      double menorPreco = livros[0].getPreco();
      double maiorPreco = livros[0].getPreco();
      String NomeMenorPreco = livros[0].getNome();
      String NomeMaiorPreco = livros[0].getNome();

      for (int i = 1; i < livros.length; i++) {
            if (livros[i].getPreco() < menorPreco) {
                menorPreco = livros[i].getPreco();
                NomeMenorPreco = livros[i].getNome();
            }
            if (livros[i].getPreco() > maiorPreco) {
                maiorPreco = livros[i].getPreco();
                NomeMaiorPreco = livros[i].getNome();
            }
        }

        System.out.println("Nome: " + NomeMenorPreco + " | Menor preço: " + menorPreco);
        System.out.println("Nome: " + NomeMaiorPreco + " | Maior preço: " + maiorPreco);

}
}

