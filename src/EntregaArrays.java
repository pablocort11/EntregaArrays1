import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class EntregaArrays {
    public static void main(String[] args) {
        EliminarPosicion();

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

    //3.1
    public static void InsertarPosicion(){
        Scanner sc = new Scanner(System.in);
        int [] list = {10,20,30,40,50,60,0,0,0,0};
        int ocupados = 6;
        System.out.println("Introduce la posicion");
        int num = sc.nextInt();
        System.out.println("Introduce el valor");
        int valor = sc.nextInt();
        if (ocupados == list.length || num < 0 || num > ocupados){
            System.out.println("Error, la lista esta completa o posicion incorrecta");
        }else {
            for (int i = ocupados; i > num ; i--) {
                list[i] = list[i -1];
            }
            list[num] = valor;
            for (int i = 0; i < ocupados; i++) {
                System.out.print(list[i] + " ");
            }
            System.out.print("\n");
        }
    }

    //3.2
    public static void EliminarPosicion(){
        Scanner sc = new Scanner(System.in);
        int [] list = {10,20,30,40,50,60,0,0,0,0};
        int ocupados = 6;
        System.out.println("Introduce la posicion para eliminar");
        int num = sc.nextInt();

        if (ocupados == list.length || num < 0 || num > ocupados){
            System.out.println("Error, la lista esta completa o posicion incorrecta");
        }else {
            for (int i = num; i < ocupados ; i++) {
                list[i] = list[i + 1];
            }
            list[ocupados -1] = 0;
            ocupados--;
        }
        System.out.println(Arrays.toString(list));
    }




}
