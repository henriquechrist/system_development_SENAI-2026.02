package sistema;
public class mainNotas {
    public static void main(String[] args) throws Exception {
       
        double  vetorNotas[] = new double[]{7.5,9.0,4.5,8.0,6.0};

        System.out.println("Notas do Aluno sem ordenação: ");

        for (int i = 0; i < vetorNotas.length; i++) {                           //sem ordemação
            System.out.print("Nota " + (i + 1) + ": " + vetorNotas[i] + "\t");
        }

        int trocas= 0 ;

        System.out.println("\n\nNotas do Aluno em ordem crescente: ");      //crescente
        for (int i = 0; i < vetorNotas.length - 1; i++) {
            for (int j = 0; j < vetorNotas.length - 1 - i; j++) {
                if (vetorNotas[j] > vetorNotas[j + 1]) {
                    double aux = vetorNotas[j];
                    vetorNotas[j] = vetorNotas[j + 1];
                    vetorNotas[j + 1] = aux;
                    trocas++;
                }
            }
        }

        for (int i = 0; i < vetorNotas.length; i++) {                           
            System.out.print("Nota " + (i + 1) + ": " + vetorNotas[i] + "\t");
        }

        System.out.println("\n\nNúmero de trocas realizadas: " + trocas);

        System.out.println("\nNotas do Aluno em ordem decrescente: ");      //decrescente
        for (int i = 0; i < vetorNotas.length - 1; i++) {
            for (int j = 0; j < vetorNotas.length - 1 - i; j++) {
                if (vetorNotas[j] < vetorNotas[j + 1]) {
                    double aux = vetorNotas[j];
                    vetorNotas[j] = vetorNotas[j + 1];
                    vetorNotas[j + 1] = aux;
                    trocas++;
                }
            }
        }

        for (int i = 0; i < vetorNotas.length; i++) {                           
            System.out.print("Nota " + (i + 1) + ": " + vetorNotas[i] + "\t");
        }

        System.out.println("\n\nNúmero de trocas realizadas: " + trocas);

    }
}
