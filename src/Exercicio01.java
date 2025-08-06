import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        System.out.print("Digite um número inteiro (somente positivos):");
        numero = sc.nextInt();

        for (int cont = 1; cont <= numero; cont++) {
            if (numero % cont == 0) {
                System.out.printf("divisor: %d", cont);
            }
        }
    }
}
