import java.util.Scanner;

public class Práctica4 {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduzca el ISBN: ");
        int n = teclado.nextInt();
        String numint = Integer.toString(n);

        if (10 == numint.length()) {
            int t_numint = numint.length() - 1;
            for (int i = 0; i <= 10; i++) {
                int contar = numint.charAt(i);

                System.out.println(contar);

            }
        }
    }
}
