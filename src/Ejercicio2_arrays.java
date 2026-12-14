import java.util.Arrays;

public class Ejercicio2_arrays {
    static void main() {
        int v [] = {1,2,3,4,5};
        System.out.println("Array original: "+ Arrays.toString(v));
        int v2 [] = new int[v.length];

        for (int i = 0; i<= (v.length-1); i++){
            v2[v.length-1-i] = v[i];

        }
        System.out.println("Array invertido: " + Arrays.toString(v2));
    }
}
