import java.util.ArrayList;
import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> lista = new ArrayList<>();

        lista.add("arroz");
        lista.add("feijao");
        lista.add("leite");
        lista.add("pao");
        lista.add("cafe");

        System.out.print("Digite um produto: ");
        String p = sc.nextLine();

        if (lista.contains(p)) {
            System.out.println("tem na lista");
        } else {
            System.out.println("nao tem");
        }
    }
}