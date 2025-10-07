import java.util.Scanner;

public class ex9 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        Double horas;
        Double h1, h2, h3, h4;
        Double aumento, salarioFinal;
        
        System.out.println("Valor da hora:");
        horas = scan.nextDouble();
        
        System.out.println("Digite a quantidade de horas da 1ª semana:");
        h1 = scan.nextDouble();
        
        System.out.println("Digite a quantidade de horas da 2ª semana:");
        h2 = scan.nextDouble();
        
        System.out.println("Digite a quantidade de horas da 3ª semana:");
        h3 = scan.nextDouble();
        
        System.out.println("Digite a quantidade de horas da 4ª semana:");
        h4 = scan.nextDouble();
        
        System.out.println("Digite a porcentagem do aumento / caso não tenha, digite 0:");
        double porcentagem = scan.nextDouble();

        aumento = porcentagem / 100;
        salarioFinal = ((h1 + h2 + h3 + h4) * horas) * (1 + aumento);
        
        System.out.println("O salário do colaborador será: R$ " + salarioFinal); 
    }
}

