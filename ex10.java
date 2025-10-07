import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        float investimento, resultado;

        System.out.println("digite o valor do investimento");
        investimento = scan.nextFloat();

        resultado = (float) ((investimento*0.85) + investimento);
        System.out.println("o retorno sera de:" + resultado);
    }
}
