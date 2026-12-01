package contaBancaria;

public class ContaBancaria {
    
    //ATRIBUTOS DA CLASSE
    private String titular;
    private int numeroConta;   
    private int agencia;
    private double saldo;

    //CONSTRUTOR DA CLASSE
    public ContaBancaria(String titular, int numeroConta, int agencia) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.saldo = 0.0;
    }

    //GETTERS DA CLASSE
    
    public String getTitular() {
        return titular;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public int getAgencia() {
        return agencia;
    }

    public double getSaldo() {
        return saldo;
    }
    

    //SETTERS DA CLASSE

    public void setTitular(String titular){
        if (titular.isBlank()){
            System.out.println("Nome do titular inválido! O nome não pode ser vazio.");
            return;
        } 
        else 
            {
            this.titular = titular;
        }
    }


    //FUNÇÕES DA CLASSE
    public void depositar(double valor){

        if(valor >0){
            saldo += valor;
            System.out.println("Depósito de"+valor+" realizado com sucesso!");
            return;
        }
        else
            {
            System.out.println("Valor de depósito inválido!");
            depositar(valor);
            return;
        }

    }

    public void sacar(double valor){

        if(valor >0){
            saldo -= valor;
            System.out.println("Saque de"+valor+" realizado com sucesso!");
            return;
        }
        else{
            System.out.println("Valor de saque inválido!");
            sacar(valor);
            return;
     
        }
    }


    
}

