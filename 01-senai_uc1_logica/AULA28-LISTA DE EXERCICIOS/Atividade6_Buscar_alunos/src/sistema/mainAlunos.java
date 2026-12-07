package sistema;
public class mainAlunos {
    public static void main(String[] args) throws Exception {
        System.out.println("Sistema de média de alunos");

        funcAlunos[] alunos = new funcAlunos[4];
        alunos[0] = new funcAlunos("Luiz", 8.5);
        alunos[1] = new funcAlunos("Patricia", 5.5);
        alunos[2] = new funcAlunos("Severino", 7.25);
        alunos[3] = new funcAlunos("Jackson", 9.0);

        for (int i = 0; i < alunos.length; i++) {
            System.out.println(alunos[i].getNome() + " | Média: " + alunos[i].getMedia());
        }

        String nomeBusca = "Patricia";
        int indice = funcAlunos.buscarPorNome(alunos, nomeBusca);
        if (indice != -1) {
            System.out.println("Aluno " + nomeBusca + " encontrado: " + alunos[indice].getNome() + " | Média: " + alunos[indice].getMedia());
        } else {
            System.out.println("Aluno não encontrado.");
        }

        String nomeBusca2 = "Eduardo";
        int indice2 = funcAlunos.buscarPorNome(alunos, nomeBusca2);
        if (indice2 != -1) {
            System.out.println("Aluno " + nomeBusca2 + " encontrado: " + alunos[indice2].getNome() + " | Média: " + alunos[indice2].getMedia());
        } else {
            System.out.println("Aluno não encontrado.");
        }
    }
}
