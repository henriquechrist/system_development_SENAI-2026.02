//Exercicio Sobrecarga e Metodos

package pessoa;
public class Pessoa {

    //atributos
    private String nome;
    private int idade;
    private String email;
    
    //contrutores
    //1- todos os atributos
    public Pessoa(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }
   
    //2- apenas nome e idade
    
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        this.email = "Não informado";
    }

    //3- apenas nome

    public Pessoa(String nome) {   
        this.nome = nome;
        this.idade = 0;
        this.email = "Não informado";
    }
    
    //exibir
    public void exibir() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Email: " + email);
    }




}
 