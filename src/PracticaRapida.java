import java.util.ArrayList;

public class PracticaRapida {
    public static void main(String[] args) {
        String [] cosas = {"libro", "estuche", "agua", "bocadillo"};
        ArrayList <String> mochila = new ArrayList<>();

        for(String s: cosas){
            mochila.add(s);
        }
        System.out.println(mochila);
        System.out.println(mochila.size());
        mochila.set(2, "zumo");
        mochila.remove(0);
        mochila.add(1, "portatil");

        System.out.println("La lista es: " + mochila + " y el tamaño es: " + mochila.size());
        //dice si la contiene en el arraylist
        System.out.println(mochila.contains("comida"));
        //da la posicion
        System.out.println(mochila.indexOf("bocadillo"));
    }
}
