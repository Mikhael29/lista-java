import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String senha;

        do {
            System.out.print("Senha: ");
            senha = sc.nextLine();

            if (!senha.equals("Java2026")) {
                System.out.println("errado");
            }

        } while (!senha.equals("Java2026"));

        System.out.println("acesso liberado");
    }
}