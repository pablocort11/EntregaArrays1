import java.util.Arrays;
import java.util.Scanner;

public class EntregaPreExamenPCG {
    public static void main(String[] args) {
        //6.4
        Scanner sc = new Scanner(System.in);
        String[] codigos = new String[50];
        String[] nombres = new String[50];
        double[] precios = new double[50];
        int[] unidades = new int[50];
        int ocupados = 0;

        boolean salir = false;
        do{
            System.out.println("Eliga una Opcion:");
            System.out.println("0. Salir");
            System.out.println("1. Alta del producto");
            System.out.println("2. Baja del producto");
            System.out.println("3. Vender Producto");
            System.out.println("4. Ordenar por nombre");

            int opcion = sc.nextInt();

            //Alta del producto
            switch (opcion) {
                case 0:
                    salir = true;
                    break;

                case 1:
                    System.out.print("Ingrese el código del producto: ");
                    String codigoProducto = sc.next();


                    if(ocupados == 50){
                        System.out.println("el array está lleno");
                    }else{
                        boolean hayRepetidos = false;
                        for(int i = 0; i< ocupados;i++){
                            if(codigos[i].equalsIgnoreCase(codigoProducto)){
                                hayRepetidos = true;
                            }
                        }
                        //si no hay inserto y si hay paso del tema
                        if(hayRepetidos == true){
                            System.out.println("El elemento esta repetido");


                        }else{
                            System.out.print("Nombre del producto: ");
                            String nombreProducto = sc.next();
                            System.out.print("Precio del producto: ");
                            double precioProducto = sc.nextDouble();
                            System.out.println("Unidades del producto: ");
                            int unidadProducto = sc.nextInt();

                            codigos[ocupados] = codigoProducto;
                            nombres[ocupados] = nombreProducto;
                            precios[ocupados] = precioProducto;
                            unidades[ocupados] = unidadProducto;
                            ocupados++;
                        }
                    }
                    break;
                //Dar de baja
                case 2:
                    System.out.print("Ingrese el código del producto (Para eliminar): ");
                    String codProducto = sc.next();
                    int c = -1;
                    for (int i = 0; i < ocupados; i++) {
                        if (codigos[i].equalsIgnoreCase(codProducto)){
                            c = i;
                            break;
                        }
                    }
                    if (c == -1){
                        System.out.println("Codigo no encontrado");
                    }else {
                        for (int j = c; j < ocupados; j++) {
                            codigos[j] = codigos[j + 1];
                            nombres[j] = nombres[j + 1];
                            precios[j] = precios[j + 1];
                            unidades[j] = unidades[j + 1];
                        }
                        ocupados--;
                    }
                    break;
                case 3:
                    System.out.println("Introduce un codigo ");
                    String venta = sc.nextLine();
                    sc.nextLine();
                    System.out.println("Introduzca una cantidad a vender");
                    int nvender = sc.nextInt();
                    int posVender = -1;


                    for (int i = 0; i < ocupados && posVender == -1; i++) {
                            if (venta.equalsIgnoreCase(codigos[i])){
                                posVender = i;
                            }
                    }
                    if (posVender == -1){
                        System.out.println("No existe el numero");
                    }else {
                        if (unidades[posVender] == 0){
                            System.out.println("No hay unidades");
                        } else if (unidades[posVender] >= nvender) {
                            System.out.println("el importe es: " + (nvender*precios[posVender]));
                            unidades[posVender] = unidades[posVender] - nvender;
                        }else {
                            System.out.println("No hay suficiente stock");
                        }
                    }
                    break;

                case 4:
                    boolean hayc = false;
                    for (int i = 0; i < ocupados; i++) {
                        for (int j = 0; j < ocupados - i - 1; j++) {
                            if (nombres[j].compareToIgnoreCase(nombres[j + 1]) > 0){
                                String aux  = nombres[j];
                                nombres[j] = nombres[j + 1];
                                nombres[j + 1] = aux;

                                aux = codigos[j];
                                codigos[j] = nombres[j + 1];
                                codigos[j + 1] = aux;

                                double auxPrecio = precios[j];
                                precios[j] = precios[j + 1];
                                precios[j + 1] = auxPrecio;

                                int auxunidad = unidades[j];
                                unidades[j] = unidades[j + 1];
                                unidades[j + 1] = auxunidad;
                                hayc = true;
                            }
                            if (!hayc){
                                System.out.println("Ya hay cambios");
                            }
                        }
                    }
                    System.out.println("CODIGO\tNOMBRE\tPRECIO\tUNIDADES");

                    for (int i = 0; i < ocupados; i++) {
                        System.out.println(codigos[i] + "\t" + nombres[i] + "\t" + precios[i] + "\t" + unidades[i]);
                    }
                    break;

                default:
                    break;
            }
            System.out.println(Arrays.toString(codigos));
            System.out.println(Arrays.toString(nombres));
            System.out.println(Arrays.toString(precios));
            System.out.println(Arrays.toString(unidades));
        }while(!salir);
    }
}
