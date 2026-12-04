import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Ej6_1PractExamen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nomequipos;
        int clubs;
        do {

            System.out.println("Introduce los equipos: ");
            clubs = sc.nextInt();

        }while (clubs < 4 || clubs > 10);
        String [] equipos = new String[clubs];
        Integer [][] resultados = new Integer[clubs][3];
        int [] puntos = new int[clubs];
        Integer puntosTotales = 0;
        sc.nextLine();

        for (int i = 0; i < clubs; i++) {
            System.out.println("Introduce el nombre de los equipos");
            nomequipos = sc.nextLine();
            equipos[i] = nomequipos;
            System.out.println("Introduce los resultados Victoria - Empate - Derrota");
            resultados [i][0] = sc.nextInt();
            resultados [i][1] = sc.nextInt();
            resultados [i][2] = sc.nextInt();
            puntos[i] += (resultados[i][0] * 3) + (resultados[i][1]);
            puntosTotales += puntos[i];
            sc.nextLine();
        }
        for (int pasadas = 0; pasadas < puntos.length; pasadas++) {
            for (int i = 0; i < puntos.length - pasadas - 1; i++) {
                if (puntos[i] < puntos[i + 1]){
                    //intercambio
                    int pos1 = puntos[i];
                    puntos[i] = puntos[i +1];
                    puntos[i + 1] = pos1;

                    //intercambio Strings (Nombres)
                    String aux = equipos[i];
                    equipos[i] = equipos[i+1];
                    equipos[i+1] = aux;

                    //Intercambio resultados
                    Integer[] auxv = resultados[i];
                    resultados[i] = resultados[i+1];
                    resultados[i + 1] = auxv;

                    System.out.println(Arrays.toString(equipos));
                    System.out.println(resultados[i][0] + " " + resultados[i][1] + " " + resultados[i][2]);
                    System.out.println(Arrays.toString(puntos));
                }
            }
        }
        for (int i = 0; i < equipos.length; i++) {
            System.out.println(equipos[i] + "--> Ganados: " +
                    resultados[i][0] + " --> Empates: " + resultados[i][1] +
                    " --> Perdidos:  " + resultados[i][2] + " --> Puntos " + puntos[i]);
        }

        System.out.println(equipos[equipos.length - 1]);
        System.out.println(equipos[equipos.length - 2]);

        double media = puntosTotales.doubleValue() / clubs;

        int contador = 0;
        for (int i = 0; i < equipos.length; i++) {
            if (puntos[i] >= media){
                contador++;
            }
        }
        System.out.println(" Media: " + media);
        System.out.println(" Equipos con mas o igual puntos que la media de puntos: " + contador);

    }
}
