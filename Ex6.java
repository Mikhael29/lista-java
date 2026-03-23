import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Número: ");
        int n = sc.nextInt();

        if (n % 2 == 0) {
            System.out.println("é par");
        } else {
            System.out.println("é impar");
        }
    }
}