package sistema;
public class mainLivros {
    public static void main(String[] args) throws Exception {
       
        funcLivros[] livros = new funcLivros[5];
        livros[0] = new funcLivros("Livro A", 29.90);
        livros[1] = new funcLivros("Livro B", 39.90);
        livros[2] = new funcLivros("Livro C", 49.90);
        livros[3] = new funcLivros("Livro D", 59.90);
        livros[4] = new funcLivros("Livro E", 69.90);

        int contador = 0;
        for (int i = 0; i < livros.length; i++) {
            if (livros[i].getPreco() > 50) {
                System.out.println("Nome do livro: " + livros[i].getNome());
                System.out.println("Preço do livro: " + livros[i].getPreco());
                contador++;
            }
        }
        System.out.println("Quantidade de livros acima de R$ 50,00: " + contador);

}
}

