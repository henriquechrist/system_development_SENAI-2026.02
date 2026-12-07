package sistema;
public class mainSalarios {
    public static void main(String[] args) throws Exception {
        System.out.println("\nSistema de salários");

        funcSalarios[] salarios = new funcSalarios[4];
        salarios[0] = new funcSalarios("Luiz", 3000.0);
        salarios[1] = new funcSalarios("Patricia", 2500.0);
        salarios[2] = new funcSalarios("Severino", 3200.0);
        salarios[3] = new funcSalarios("Jackson", 3500.0);

        for (int i = 0; i < salarios.length; i++) {
            System.out.println(salarios[i].getNome() + " | Salário: " + salarios[i].getSalario());
        }

        System.out.println("\nPós Aumento Salarial");

        System.out.println("\nTeste de aumentar o primeiro em 40%");

        salarios[0].aumentoSalario(40);

        System.out.println("\nTeste de aumentar todos em 10%");

        for (int i = 0; i < salarios.length; i++) {
            salarios[i].aumentoSalario(10);
            System.out.println(salarios[i].getNome() + " | Salário: " + salarios[i].getSalario());
        }   

    }
}
