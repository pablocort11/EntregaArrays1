import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class EntregaArrays {
    public static void main(String[] args) {
        Tienda();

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

    //3.6
    public static void Tienda(){
        String productos [] = new String[5];
        double precios [] = new double [5];
        int stock [] = new int [5];
        int ocupados = 5;

        productos[0] = "Teclado";
        productos[1] = "Pantalla";
        productos[2] = "Mando";
        productos[3] = "Cascos";
        productos[4] = "Raton";

        precios[0] = 30;
        precios[1] = 120;
        precios[2] = 20;
        precios[3] = 25;
        precios[4] = 100;

        stock[0] = 3;
        stock[1] = 10;
        stock[2] = 20;
        stock[3] = 40;
        stock[4] = 9;

        Scanner sc = new Scanner(System.in);

        System.out.printf("%-20s %-12s %-10s%n", "Producto", "Precio", "Stock");
        System.out.println("------------------------------------------------------");
        for (int i = 0; i < ocupados; i++) {
            System.out.printf("%-20s %-12.2f %-10d%n",
                    productos[i], precios[i], stock[i]);
        }
        System.out.println("Introduce un producto");
        String buscar = sc.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < ocupados; i++) {
            if (productos[i].equalsIgnoreCase(buscar)){
                System.out.println("Precios: " + precios[i]);
                System.out.println("Stock: " + stock[i]);
                encontrado = true;
            }
        }
        if (!encontrado){
            System.out.println("Producto no encontrado");
        }
        int caro = 0;
        int menor = 0;

        for (int i = 1; i < ocupados ; i++) {
            if (precios[i] > precios[caro]){
                caro = i;
            }
            if (stock[i] < stock[menor]){
                menor = i;
            }
        }

        System.out.println("El producto mas caro es: " + productos[caro]);
        System.out.println("El producto con menos stock es: " + productos[menor]);

        double total = 0;

        for (int i = 0; i < ocupados; i++) {
            total = total + (precios[i] * stock[i]);
        }
        System.out.println("Valoracion total: " + total);
    }
    //4.2






}
