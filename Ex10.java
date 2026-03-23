import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] n = new int[5];
        int soma = 0;

        for (int i = 0; i < 5; i++) {
            n[i] = sc.nextInt();
            soma += n[i];
        }

        int maior = n[0];
        int menor = n[0];

        for (int i = 0; i < 5; i++) {
            if (n[i] > maior) maior = n[i];
            if (n[i] < menor) menor = n[i];
        }

        double media = soma / 5.0;

        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
        System.out.println("Media: " + media);
    }
}