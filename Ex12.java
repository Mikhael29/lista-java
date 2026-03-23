import java.util.Scanner;

class Aluno {
    String nome;
    int idade;
    double[] notas = new double[3];
}

public class Ex12 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Aluno a = new Aluno();

        System.out.print("Nome: ");
        a.nome = sc.nextLine();

        System.out.print("Idade: ");
        a.idade = sc.nextInt();

        double soma = 0;

        for (int i = 0; i < 3; i++) {
            System.out.print("Nota: ");
            a.notas[i] = sc.nextDouble();
            soma += a.notas[i];
        }

        double media = soma / 3;

        System.out.println("Media: " + media);

        if (media >= 7) {
            System.out.println("aprovado");
        } else {
            System.out.println("reprovado");
        }
    }
}