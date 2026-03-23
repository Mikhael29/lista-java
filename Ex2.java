import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Preço: ");
        double preco = sc.nextDouble();

        System.out.print("Desconto: ");
        double desc = sc.nextDouble();

        double novo = preco - (preco * desc / 100);

        System.out.printf("Novo valor: %.2f\n", novo);
    }
    
}