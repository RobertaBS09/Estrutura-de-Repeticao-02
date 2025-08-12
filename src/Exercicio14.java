import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int valor;
        double divisao=0;

        System.out.println("Digite um valor");
        valor=sc.nextInt();

        for( int cont =1; cont<=valor;cont++){
            if (cont%2==0){
                divisao= divisao -(double)1/cont   ;

            }else{
                divisao= divisao +(double)1/cont   ;

            }


        }
        System.out.println("y= "+divisao);

    }
}
