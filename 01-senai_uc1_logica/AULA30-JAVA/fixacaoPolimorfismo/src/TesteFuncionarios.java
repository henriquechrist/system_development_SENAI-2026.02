public class TesteFuncionarios {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Ana Souza", "123.456.789-00", 6500.00, "Tecnologia");
        Assistente assistente = new Assistente("Carlos Lima", "987.654.321-00", 2800.00, 350.00);

        System.out.println("Dados do gerente:");
        gerente.exibirDados();
        System.out.println("Setor: " + gerente.getSetor());

        System.out.println();
        System.out.println("Dados do assistente:");
        assistente.exibirDados();
        System.out.println("Adicional: " + assistente.getAdicional());
    }
}
