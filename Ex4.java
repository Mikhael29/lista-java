import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Idade: ");
        int idade = sc.nextInt();

        int dias = idade * 365;

        System.out.println("Olá " + nome + ", você viveu " + dias + " dias");
    }
}