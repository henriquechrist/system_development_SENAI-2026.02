public class Gerente extends Funcionario {
    private String setor;

    public Gerente(String nome, String cpf, double salario, String setor) {
        super(nome, cpf, salario);
        this.setor = setor;
    }

    @Override 
    public void aumentarSalario(double percentual) {
        super.aumentarSalario(percentual + 10); 
    }

    public String getSetor() {
        return setor;
    }

    @Override
    public String toString() {
        return super.toString() + "\nSetor: " + setor;
    }
}
