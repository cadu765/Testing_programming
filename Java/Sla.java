import javax.swing;
Package primeiroprograma;
public class PrimeiroPrograma {
  public static void main(String[] args) {
    mostraMeuNome(nome:"Cadu", idade:15);
    System.out.print("olá mundo");
    System.out.println("pula linha println");
    System.out.println("NÃO esquece ;");
    /*primitivos alias isso é um comentário*/
    int numero =32; // 32 bits, não armazena apartir de 2 milhões e pouco, depois disso usa long.
    char letra='c'; // 16 bits
    double altura=1.77; // 16 bits
    long NumeroLongo=9999L; // 64 bits
    /*tipos não primitivos*/
    string nome = "Cadu"
    nome.toUpperCase();
    string u=nome.charAt(3);
    /*a diferença é que não primitivo tem atributos e não primitivos não tem*/
  }
  private static void mostraMeuNome(string nome){
    System.out.println("meu nome é " + nome + "e minha idade é" + idade);
  }
}