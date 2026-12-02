import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Saludo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] v = br.readLine().split(" ");
        int n = Integer.parseInt(v[0]);
        int k = Integer.parseInt(v[1]);
        if (k == 0){
            for (int i = 0; i < n; i++){
                System.out.println("HOLA OICV");
            }
        }else if (k == 1) {
            String nom = br.readLine();
            int nom_1 = Integer.parseInt(nom);
            for (int i = 0; i < n; i++ ){
                System.out.println("Hola");

            }

        }

    }
}


//BufferedReader br = new BufferedReader(
//        new InputStreamReader(System.in));
//
//String[] v = br.readLine().split(" ");