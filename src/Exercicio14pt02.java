import java.util.Scanner;

public class Exercicio14pt02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int valor;
        double divisao=0;
        int sinal=1;

        System.out.println("Digite um valor");
        valor=sc.nextInt();

        for( int cont =1; cont<=valor;cont++){
            divisao=divisao+(double) 1/cont *sinal;
            sinal =sinal *-1;

        }
        System.out.println("y= "+divisao);

    }
}
