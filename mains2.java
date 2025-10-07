import java.util.Scanner;

public class mains2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        float base, altura, area;

        System.out.println("informe a base");
        base = scan.nextFloat();
        System.out.println("informe a altura");
        altura = scan.nextFloat();

        area = ((base * altura) / 2);
        System.out.println("a area sera");
    }
}
