package contaBancaria;

public class mainExercicio {
    public static void main(String[] args) {


        //CRIAÇÃO DE OBJETOS DA CLASSE contaBancaria
        ContaBancaria c1 = new ContaBancaria("João", 12345, 6789);

        c1.depositar(1000.0);
        c1.sacar(500.0);
        c1.setTitular("");

        System.out.println("Titular: " + c1.getTitular());
        System.out.println("Número da Conta: " + c1.getNumeroConta());
        System.out.println("Agência: " + c1.getAgencia());
        System.out.println("Saldo: " + c1.getSaldo());  

    }

}
