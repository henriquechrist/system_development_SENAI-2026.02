package sistema;
public class mainLivros {
    public static void main(String[] args) throws Exception {
       
        funcLivros[] livros = new funcLivros[5];
        livros[0] = new funcLivros("Livro A", 29.90);
        livros[1] = new funcLivros("Livro B", 39.90);
        livros[2] = new funcLivros("Livro C", 49.90);
        livros[3] = new funcLivros("Livro D", 59.90);
        livros[4] = new funcLivros("Livro E", 69.90);

        double somaPrecos = 0, mediaPrecos = 0;

        for (int i = 0; i < livros.length; i++) {
            somaPrecos += livros[i].getPreco();
            System.out.println( livros[i].getNome() + " | " + livros[i].getPreco());
        }

        mediaPrecos = somaPrecos / livros.length;
        System.out.println("Soma dos preços dos livros: R$" + somaPrecos);
        System.out.println("Média dos preços dos livros: R$" + mediaPrecos);

}
}

