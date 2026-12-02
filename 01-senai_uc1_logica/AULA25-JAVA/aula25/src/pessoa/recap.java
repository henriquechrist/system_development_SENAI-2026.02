package pessoa;
public class recap{
 
  static void apresentar(){

    System.out.println("Olá, seja bem-vindo ao sistema!");

  }

  static void apresentar(String nome){

    System.out.println("Olá, " + nome + ", seja bem-vindo ao sistema! Esta função tem sobrecarga!");

  }

  static void apresentar(String nome, int idade){
    System.out.println("Olá, " + nome + ", sua idade é " + idade + " anos. Seja bem-vindo ao sistema! Esta função tem sobrecarga!");
  }
 
 
 
    public static void main(String[] args) throws Exception {
        apresentar(); //chamando a função sem sobrecarga
        apresentar("João"); //chamando a função com sobrecarga
        apresentar("João",24); //chamando a função com sobrecarga

        
    }
}
