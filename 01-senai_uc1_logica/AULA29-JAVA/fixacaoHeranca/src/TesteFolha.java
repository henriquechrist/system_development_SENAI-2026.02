public class TesteFolha {
    public static void main(String[] args) {

        Funcionario[] funcionarios = new Funcionario[3];

        funcionarios[0] = new Funcionario("Rita", "123.456.789-00", 3000.0);
        funcionarios[1] = new Gerente("Marcos", "987.654.321-00", 3000.0, "Vendas");
        funcionarios[2] = new Assistente("Julia", "456.789.123-00", 2500.0, 300.0);

        for (Funcionario funcionario : funcionarios) {
            funcionario.aumentarSalario(10);
            System.out.println(funcionario);
            System.out.println();
        }
        for (Funcionario funcionario : funcionarios) {
            funcionario.exibirDados();
            System.out.println();
        }
    }

}
