import java.util.Scanner;

public class Exercicicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        int total = 0;

        System.out.println("Digite um número -->");
        numero = sc.nextInt();
        if (numero<1){
            System.out.println("Tem que ser um número inteiro");
        }

        for (int cont = 2; cont < numero; cont++) {
            if (numero % cont-1 == 0) {
                total++;
                break;
            }
        }
        if (total==0){
            System.out.println("é primo");
        }else{
            System.out.println("não é primo");
        }
        }


    }


