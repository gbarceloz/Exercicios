
import java.util.Scanner;

public class Controle {

    private static final Scanner teclado = new Scanner(System.in);

    public static String leString() {
        return teclado.nextLine();
    }

    public static int leInteito() {

        while (true) {
            try {
                return Integer.parseInt(teclado.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido:");
            }
        }
    }
}

