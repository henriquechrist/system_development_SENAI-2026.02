package sistema;
public class funcAlunos {

private String nome;
private double media;

    public funcAlunos(String nome, double media ) {
        this.nome = nome;
        this.media = media;

    }

    public String getNome() {
        return nome;

    }

    public double getMedia() {
        return media;
    }


    static int buscarPorNome(funcAlunos[] alunos,
    String nome){
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i].getNome().equalsIgnoreCase(nome)) {
                return i;
            }
            }
        return -1;
    }   
}
