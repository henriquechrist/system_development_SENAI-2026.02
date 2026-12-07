package sistema;
public class mainLivros {
    public static void main(String[] args) throws Exception {
       
        funcLivros[] livros = new funcLivros[5];
        livros[0] = new funcLivros("Livro A", 29.90, "Autor A");
        livros[1] = new funcLivros("Livro B", 39.90, "Autor A");
        livros[2] = new funcLivros("Livro C", 49.90, "Autor B");
        livros[3] = new funcLivros("Livro D", 59.90, "Autor B");
        livros[4] = new funcLivros("Livro E", 69.90, "Autor C");

        String autorProcurado = "Autor A";
        int contador = 0;

        for (funcLivros livro : livros) {
            if (livro.buscarAutor(autorProcurado)) {
                contador++;
            }
        }

        System.out.println("Número de livros do autor " + autorProcurado + ": " + contador);

        
        String autorProcurado2 = "Autor D";
        int contador2 = 0;

        for (funcLivros livro : livros) {
            if (livro.buscarAutor(autorProcurado2)) {
                contador2++;
            }
        }

        System.out.println("Número de livros do autor " + autorProcurado2 + ": " + contador2);
}
}

