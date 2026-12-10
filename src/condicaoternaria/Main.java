package condicaoternaria;

public class Main {
    public static void main(String[] args){
        String palavra = "sucesso";

        String palavraReturn = palavra.equals("sucesso") ? "Você venceu" : "Você perdeu";

        System.out.println(palavraReturn);

        int numero = 27;
        int resultado = numero == 25 ? numero : 25;
        System.out.println(resultado);


    }
}
