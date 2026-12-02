package pacoteProdutos;
import java.util.Scanner;


public class mainProduto {
    public static void main(String[] args) throws Exception {
        
        Scanner sc = new Scanner(System.in);
        
        funcoesProduto p1 = new funcoesProduto("Notebook", 2500.00, 10);
        funcoesProduto p2 = new funcoesProduto("Smartphone", 1500.00);

        System.out.println("Produto 1: " + p1.getNome() + ", Preço: " + p1.getPreco() + ", Quantidade: " + p1.getQuantidade());
        System.out.println("Produto 2: " + p2.getNome() + ", Preço: " + p2.getPreco() + ", Quantidade: " + p2.getQuantidade());

        System.out.println("\nAdicione estoque ao produto 1:");
            int quantidade = sc.nextInt();
            p1.setquantidade(quantidade);
        
        System.out.println("\nAdicione estoque ao produto 2:");
            int quantidade2 = sc.nextInt();
            p2.setquantidade(quantidade2);
        
        sc.close();
       
        System.out.println("\nApós as alterações, os produtos estão assim:");
        System.out.println("Produto 1: " + p1.getNome() + ", Preço: " + p1.getPreco() + ", Quantidade: " + p1.getQuantidade());
        System.out.println("Produto 2: " + p2.getNome() + ", Preço: " + p2.getPreco() + ", Quantidade: " + p2.getQuantidade());

        
    
        


    }
}
