package sistemas;
public class MainVetor {
    public static void main(String[] args) throws Exception {
        
        Produtos[] produtos = new Produtos[4];
        produtos[0] = new Produtos("Caneta", 15.00, 10);
        produtos[1] = new Produtos("Lápis", 5.00, 20);
        produtos[2] = new Produtos("Borracha", 2.00, 15);
        produtos[3] = new Produtos("Caderno", 10.00, 8);

        double valorDoEstoque = 0;
        double valorEstoqueTotal = 0;
        int indiceMenorEstoque = 0;
        Produtos maiorEstoque = produtos[0];

        for (int i = 0; i < produtos.length; i++) {
            System.out.println("Produto " + (i + 1) + ":");
            produtos[i].exibirProduto();
            System.out.println();
        }

        for (int i =0; i < produtos.length; i++) {
            valorDoEstoque = produtos[i].getPreco() * produtos[i].getQuantidade();
            valorEstoqueTotal += valorDoEstoque;
            if (produtos[i].getQuantidade() > maiorEstoque.getQuantidade()) {
                maiorEstoque = produtos[i];
            }
            if (produtos[i].getQuantidade() < produtos[indiceMenorEstoque].getQuantidade()) {
                indiceMenorEstoque = i;
            }
        }

        System.out.println("Valor total do estoque: " + valorEstoqueTotal);
        System.out.println("Produto com maior estoque:");
        maiorEstoque.exibirProduto();
        System.out.println("Produto com menor estoque:");
        System.out.println("Produto: " + produtos[indiceMenorEstoque].getNome()
                + " Quantidade: " + produtos[indiceMenorEstoque].getQuantidade());

        System.out.println("Iniciando busca de produtos por nome...");
        int indice = Produtos.buscarNome(produtos, "Caneta");
        if (indice != -1) {
            System.out.println("Produto encontrado:");
            produtos[indice].exibirProduto();
        } else {
            System.out.println("Produto não encontrado.");
        }
    }
}
