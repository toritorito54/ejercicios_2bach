import java.util.Arrays;

public class Ejercicio3_arrays {

    static void main() {
        int v[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 3};
        System.out.println(Arrays.toString(v));
        int contador = 0;

        for (int i = 0; i <= (v.length - 1); i++) {
            if (v[i] == 3) {
                contador++;
            }

        }
        System.out.println("El número 3 aparece "+ contador + " veces");
    }
}
