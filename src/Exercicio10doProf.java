import java.util.Scanner;

public class Exercicio10doProf {

    public static void main(String[] args) {
        Scanner sc= new Scanner( System.in);
         int totalp,tipo;

         double totalcompra=0;

        System.out.println("Digite o total de produtos:");
        totalp=sc.nextInt();
        for (int cont=1; cont<=totalp;cont++){
            System.out.print("Preco do produto"+ cont+"-->");
            totalcompra=totalcompra +sc.nextDouble();
        }

        System.out.println("\n Total da compra: R$ "+totalcompra);
        System.out.println("Digite:\n 1 para pagamento à vista ou \n 2 para pagamento parcelado");
        tipo=sc.nextInt();

        switch (tipo){
            case 1 -> totalcompra= totalcompra*0.9;
            case 2 -> totalcompra = totalcompra*1.155;
        }
        System.out.printf("\n Total final da Compra R$ %.2f",totalcompra);
    }
}
