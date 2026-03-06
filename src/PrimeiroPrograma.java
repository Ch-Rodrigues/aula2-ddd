import java.util.Scanner;

public class PrimeiroPrograma {
    public static void main(String[] args) {
        //Leitura de dados - part1
        Scanner leitor = new Scanner(System.in); //Habilita os comandos "Next"
        System.out.println("Digite seu nome: ");
        int idade;
        boolean casado;
        String nome;
            nome = leitor.nextLine(); //Faz com que o sistema capture as linhas de texto
        System.out.println("Digite sua idade: ");
            idade = leitor.nextInt(); //O Sistema transforma a variável "Int" em "String" e a captura
        System.out.println("Bem vindo(a) " + nome);
        System.out.println("Você é casado?: ");
            casado = leitor.nextBoolean();



    }
}