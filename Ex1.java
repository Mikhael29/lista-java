import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um valor em metros: ");
        double m = sc.nextDouble();

        double cm = m * 100;
        double mm = m * 1000;

        System.out.println("cm: " + cm);
        System.out.println("mm: " + mm);
    }
}