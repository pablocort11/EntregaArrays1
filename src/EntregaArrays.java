import java.util.Random;
import java.util.Scanner;

public class EntregaArrays {
    public static void main(String[] args) {
        InvertirSitio();
    }
    //2.5
    public static void InvertirSitio(){
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int n;

       do {
           System.out.println("Introduce el numero");
            n = sc.nextInt();
       }while ( n <= 0);
            int [] lista = new int [n];
            for (int i = 0; i < lista.length; i++) {
                lista[i] = r.nextInt(1, 51);
                System.out.println(lista[i]);
            }
            for (int i = 0; i < lista.length / 2; i++) {
                int aux = lista[i];
                lista[i] = lista[lista.length - 1 - i];
                lista[lista.length - 1 - i] = aux;
            }
        System.out.println("Array Invertido");
        for (int i = 0; i < lista.length; i++) {
            System.out.println(lista[i]);
        }
    }

}
