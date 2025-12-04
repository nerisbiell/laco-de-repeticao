import java.util.Scanner;

public class Quadrados {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int n = entrada.nextInt();

        for (int i = 1; i <= n; i++) {
            int quadrado = i * i;
            System.out.println(i + "² = " + quadrado);
        }
    }
}
