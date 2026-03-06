import java.util.Scanner;

public class Média {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Insira o primeiro número: ");
        double n1;
        n1 = leitor.nextInt();
        System.out.println("Insira o segundo número");
        double n2;
        n2 = leitor.nextInt();
        double media = (n1+n2)/2;
        System.out.println("Seu resultado é: " + media);


    }
}
