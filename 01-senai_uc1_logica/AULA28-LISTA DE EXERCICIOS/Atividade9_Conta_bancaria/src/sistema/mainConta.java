package sistema;
public class mainConta {
    public static void main(String[] args) throws Exception {
       
        funcConta[] conta = new funcConta[5];
        conta[0] = new funcConta("Trevor", 100.00); //nome,saldo
        conta[1] = new funcConta("Michael", 200.00); //nome,saldo
        conta[2] = new funcConta("Franklyn", 500.00); //nome,saldo
        conta[3] = new funcConta("Lucia", 500.00); //nome,saldo
        conta[4] = new funcConta("Jason", 500.00); //nome,saldo

        for (int i = 0; i < conta.length; i++) {
            System.out.println("Nome: " + conta[i].getNome());
            System.out.println("Saldo: " + conta[i].getSaldo());
            System.out.println("-------------------------");
        }

        System.out.println("\nDepósito de 100.00 para contas com saldo menor que 500.00");

        for (int i = 0; i < conta.length; i++) {
            if (conta[i].getSaldo() < 500.00) {
                conta[i].depositar(100.00);
            }
        }

        for (int i = 0; i < conta.length; i++) {
            System.out.println("Nome: " + conta[i].getNome());
            System.out.println("Saldo: " + conta[i].getSaldo());
            System.out.println("-------------------------");
        }

    
}
}

