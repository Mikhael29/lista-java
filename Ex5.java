import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Salário: ");
        double s = sc.nextDouble();

        double novo = s * 1.15;

        System.out.println("Antes: " + s);
        System.out.println("Depois: " + novo);
    }
}