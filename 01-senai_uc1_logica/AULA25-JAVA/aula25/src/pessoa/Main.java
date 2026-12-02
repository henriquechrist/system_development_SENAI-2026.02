package pessoa;
public class Main {
  
    public static void main(String[] args) throws Exception {
      Pessoa p1 = new Pessoa("Joilson",25,"joisoldev@gmail.com");
      Pessoa p2 = new Pessoa("Larissa",25);
      Pessoa p3 = new Pessoa("Vanessa");

      System.out.println("Iniciando o programa");
      p1.exibir();
      System.out.println("\n");
      p2.exibir();
      System.out.println("\n");
      p3.exibir();

        
    }
}
