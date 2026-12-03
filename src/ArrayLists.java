import java.util.ArrayList;

public class ArrayLists {
    public static void main(String[] args) {
//        ArrayList<String> q = new ArrayList<>();
//        q.add("Luis");
//        q.add("Maria");
//        q.add("Jose");
//        q.add("Pedro");
//
//        System.out.println(q.size());
//
//        System.out.println(q);
//        q.set(3,"Manolo");
//        System.out.println(q);
//        q.remove("Luis");
//        System.out.println(q);
//        q.add("Luis");
//        q.add("Luis");
//        q.add("Luis");
//        q.add("Luis");
//        q.add("Luis");
//        q.add("Luis");
//        q.add("Luis");
//        System.out.println(q);

        ArrayList<Integer> x = new ArrayList<>();
        x.add(0,0);
        x.add(1,3);
        x.add(2,9);
        x.add(3,-3);
        x.add(4,8);
        x.add(5,10);
        x.set(2,5);
        x.remove(2);
        x.remove(Integer.valueOf(3));
        System.out.println(x);
    }
}
