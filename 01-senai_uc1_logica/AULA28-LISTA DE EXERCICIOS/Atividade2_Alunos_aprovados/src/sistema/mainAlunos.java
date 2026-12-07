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
            if (alunos[i].getMedia() >= 7) {
                System.out.println(alunos[i].getNome() + " | Média: " + alunos[i].getMedia() + " | Aprovado");
            }    
            }
            
        }

}

