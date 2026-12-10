import java.util.Scanner;

public class somaVetor {

    public static int soma(int[] vetor, int indice) {
        if (indice >= vetor.length) {
            return 0;
        } else {
            return vetor[indice] + soma(vetor, indice + 1);
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o tamanho do vetor: ");
        int tamanho = scanner.nextInt();
        int[] vetor = new int[tamanho];
        System.out.println("Digite os elementos do vetor:");
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = scanner.nextInt();
        }
        int resultado = soma(vetor, 0);
        System.out.println("Resultado da soma: " + resultado);
        scanner.close();
    }
}







