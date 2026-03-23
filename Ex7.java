import java.util.Scanner;

public class Ex7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int maior = a;
        int menor = a;

        if (b > maior) maior = b;
        if (c > maior) maior = c;

        if (b < menor) menor = b;
        if (c < menor) menor = c;

        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
    }
}