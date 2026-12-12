package maiornumero;

import java.util.Scanner;

public class Main {
    public static void main(String[] arg){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro numero: ");
        int n1 = scanner.nextInt();

        System.out.println("Digite o segundo numero: ");
        int n2 = scanner.nextInt();

        String resultado = n1 > n2 ? "N1 é maior" : ( n1==n2 ? "N1 é igual a N2" : "N1 é menor que N2");
        System.out.println(resultado);


        //usando if e else
        if(n1>n2){
            System.out.println("N1 é maior que N2");
        } else if (n1<n2) {
            System.out.println("N1 é Menor que N2");
        }
        else{
            System.out.println("N1 é igual a N2");
        }

    }
}
