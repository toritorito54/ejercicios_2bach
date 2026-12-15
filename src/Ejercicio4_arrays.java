import java.util.Arrays;

public class Ejercicio4_arrays {
    static void main() {

        int v [] = {1,2,3,4,5};
        int v2 [] = new int[v.length-1];

        int contador = 0;
        int borrar = 2;

        for (int i = 0; i <= v.length-1; i ++){

            if (i != borrar) {
                v2[contador] = v[i];
                contador = contador +1;

            }
        }
        System.out.println(Arrays.toString(v2));
    }
}
