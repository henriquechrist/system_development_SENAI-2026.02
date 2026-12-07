package sistema;
public class funcSalarios {

private String nome;
private double salario;

public funcSalarios(String nome, double salario) {
    this.nome = nome;
    this.salario = salario;
}

public void aumentoSalario(double percentual) {
    if (percentual > 10) {
        System.out.println("Percentual de aumento inválido.");
        return;
    }
    salario += salario * (percentual / 100);
}

public String getNome() {
    return nome;
}

public double getSalario() {
    return salario;
}

}
