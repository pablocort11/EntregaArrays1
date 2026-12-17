import java.util.ArrayList;
import java.util.Scanner;

public class Simulacro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        do {
            System.out.println("Introduce el numero de jugadores");
            n = sc.nextInt();
        }while (n < 5 || n > 20);

        int [] codigos = new int[n];
        String [] nombres = new String[n];
        int [][] resultados = new int[n][3];
        int [] puntos = new int[n];
        ArrayList<String> sancionados = new ArrayList<>();
        sc.nextLine();


        for (int i = 0; i < n; i++) {
            System.out.println("Introduce el nombre de los jugadores");
            nombres[i] = sc.nextLine();

            System.out.println("introduce el codigo (cada codigo es unico)");
            codigos[i] = sc.nextInt();


            int valor = codigos[i];
            for (int j = 0; j < i; j++) {
                if (valor == codigos[j]){
                    System.out.println("No se puede poner dos codigos iguales");
                }
            }
            do {
                System.out.println("Introduce el numero de victorias | empates o derrotas");
                resultados[i][0] = sc.nextInt();
                resultados[i][1] = sc.nextInt();
                resultados[i][2] = sc.nextInt();
                sc.nextLine();
            }while (resultados[i][0] < 0 || resultados[i][1] < 0 || resultados[i][2] < 0);
        }

        for (int i = 0; i < n; i++) {
            puntos[i] = (resultados[i][0] * 3 + resultados[i][1] * 1);
        }

        int x;
        do {
            System.out.println("Introduce el numero para entrar en el menu");
            System.out.println("========== TORNEO ==========\n" +
                    "1. Mostrar clasificación\n" +
                    "2. Buscar jugador por nombre\n" +
                    "3. Buscar jugador por código\n" +
                    "4. Mostrar estadísticas\n" +
                    "5. Gestionar sanciones\n" +
                    "6. Mostrar jugadores sancionados\n" +
                    "0. Salir\n" +
                    "============================");
            x = sc.nextInt();
            switch (x){
                case 1:
                    boolean cambios = true;
                    for (int i = 0; i < n - 1 && cambios; i++) {
                        cambios = false;
                        for (int j = 0; j < n - i - 1; j++) {
                            if (puntos[j] < puntos[j + 1]){
                                int auxcod = codigos[j];
                                codigos[j] = codigos[j + 1];
                                codigos[j +1] = auxcod;

                                String auxnom = nombres[j];
                                nombres[j] = nombres[j + 1];
                                nombres[j + 1] = auxnom;

                                int [] auxres = resultados[j];
                                resultados [j] = resultados [j + 1];
                                resultados [j + 1] = auxres;

                                int auxpunt = puntos[j];
                                puntos[j] = puntos[j + 1];
                                puntos[j + 1] = auxpunt;
                                cambios = true;
                            }
                        }
                    }

                    for (int i = 0; i < n; i++) {
                        System.out.println((i + 1) + " " + nombres[i] + " " +  codigos[i] + " " + resultados[i][0] + " " +
                                resultados[i][1]+ " " +
                                resultados[i][2]+ " " + " " + puntos[i]);
                    }
                    for (int i = 0; i < 3; i++) {
                        System.out.println("Estos son los 3 primeros: " + nombres[i]);
                    }
                    double diff;
                    for (int i = 0; i < n; i++){
                        diff = puntos[0] - puntos[i];
                        System.out.println(nombres [i] + " tiene " + diff + "  esta diferencia de puntos con el primero");
                    }
                    break;
                case 2:
                    sc.nextLine();
                    System.out.println("Introduce el nombre del jugador");
                    String pnombre = sc.nextLine();
                    boolean encontrado = false;
                    for (int i = 0; i < nombres.length; i++) {
                        if (pnombre.equalsIgnoreCase(nombres[i])){
                            encontrado= true;
                            System.out.println("Nombre: " + nombres[i] + " " + codigos[i] + " " + resultados[i][0] + " " + resultados[i][1] + " " +
                                    resultados[i][2] + " " + puntos[i]);
                            break;
                        }
                    }
                    if (encontrado == false){
                        System.out.println("No existe el jugador");
                    }
                    break;

                case 3:
                    boolean changes = true;
                    for (int i = 0; i < n - 1 && changes; i++) {
                        changes = false;
                        for (int j = 0; j < n - i - 1; j++) {
                            if (codigos[j] > codigos[j + 1]){
                                int auxcod = codigos[j];
                                codigos[j] = codigos[j + 1];
                                codigos[j +1] = auxcod;

                                String auxnom = nombres[j];
                                nombres[j] = nombres[j + 1];
                                nombres[j + 1] = auxnom;

                                int [] auxres = resultados[j];
                                resultados [j] = resultados [j + 1];
                                resultados [j + 1] = auxres;

                                int auxpunt = puntos[j];
                                puntos[j] = puntos[j + 1];
                                puntos[j + 1] = auxpunt;
                                changes = true;
                            }
                        }
                    }
                    System.out.println("Introduce el codigo del jugador");
                    int cod = sc.nextInt();
                    int pos = -1;
                    int izq = 0;
                    int dch = n - 1;
                    while (izq <= dch){
                        int mid = (izq + dch) / 2;
                        if (codigos[mid] == cod){
                            pos = mid;
                            break;
                        } else if (cod > codigos[mid]) {
                            izq = mid + 1;
                        }else {
                            dch = mid - 1;
                        }
                    }
                    if ( pos != -1){
                        System.out.println(nombres[pos]+ " " + codigos[pos] + puntos[pos]);
                    }else {
                        System.out.println("No se ha encontrado a nadie");
                    }
                    break;

                case 4:
                    int suma = 0;
                    double media;
                    for (int i = 0; i < n; i++) {
                        suma += puntos[i];
                    }
                    media = (double) suma / n;

                    int maxvic = resultados[0][0];
                    int posmax = 0;
                    for (int i = 0; i < n; i++) {
                        if (resultados[i][0] > maxvic){
                            maxvic = resultados[i][0];
                            posmax = i;
                        }
                    }
                    int minder = resultados[0][2];
                    int posmin = 0;

                    for (int i = 0; i < n; i++) {
                        if (resultados[i][2] < minder){
                            minder = resultados[i][2];
                            posmin = i;
                        }
                    }
                    int porctn = 0;
                    int cont = 0;
                    for (int i = 0; i < n; i++) {
                        if (puntos[i] > media){
                            cont++;
                        }
                    }
                    porctn = (cont * 100) / n;
                    System.out.println(porctn);


                    break;

            }
        }while (x != 0);
    }
}
