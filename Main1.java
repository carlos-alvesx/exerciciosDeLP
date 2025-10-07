import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        float salario, valorVendas, salarioFinal, bonifação;
        System.out.println("Digite o salario do funcionario");
        salario = scan.nextFloat();
        System.out.println("Digite o valor total das vendas");
        valorVendas = scan.nextFloat();

        bonifação = (float) (valorVendas*0.05);
        salarioFinal = salario + bonifação;
        System.out.println("o salario final" + salarioFinal);


    }
}
