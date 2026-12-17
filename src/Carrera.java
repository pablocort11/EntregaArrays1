import java.util.Scanner;

public class Carrera {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        do {
            System.out.println("Intorduce los corredores");
            n = sc.nextInt();
        }while (n<5 || n >20);

        String [] runners = new String[n];
        double [] tiempo = new  double[n];

        sc.nextLine();

        for (int i = 0; i < n; i++){
            System.out.println("Introduce el nombre del corredor");
            runners[i] = sc.nextLine();
            System.out.println("Ahora el tiempo que ha hecho");
            tiempo[i] = sc.nextDouble();
        }

        for (int i = 0; i < runners.length; i++) {
            
        }

    }
}
