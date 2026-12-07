package sistema;
public class mainOrdenacao {
    public static void main(String[] args) throws Exception {
        int[] numeros = {42, 7, 19, 3, 25};

        System.out.print("Antes: ");
        imprimirVetor(numeros);

        for (int i = 0; i < numeros.length - 1; i++) {
            for (int j = 0; j < numeros.length - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temporario = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temporario;
                }
            }
        }

        System.out.print("Depois: ");
        imprimirVetor(numeros);
    }

    private static void imprimirVetor(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(vetor[i]);
        }
        System.out.println();
    }
}
