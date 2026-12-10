import java.util.Scanner;

public class somaRecursiva {

    public static int soma(int n) {
        if (n == 0) {
            return 0;
        } else {
            return n + soma(n - 1);       
        }


    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = scanner.nextInt();
        int resultado = soma(n);
        System.out.println("Resultado da soma: " + resultado);
        scanner.close();
         
    
    }
}
