import java.util.Scanner;

public class ExercioScanner {
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = entrada.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = entrada.nextInt();

        int idadeFutura = idade + 10;

        System.out.println(nome + ", daqui a 10 anos voce tera " + idadeFutura + " anos.");

        entrada.close();
    }
    
}
