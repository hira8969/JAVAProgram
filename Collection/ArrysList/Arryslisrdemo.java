// package Collection.ArrysList;

import java.util.ArrayList;

public class Arryslisrdemo {
    public static void main(String[] args) {
        ArrayList al= new ArrayList();
        al.add("A");
        al.add(10);
        al.add(3.14);
        al.add(40);
        al.remove(40);
        al.set(0,"Hira" );
        // System.out.println(al[0]);
        for (Object object : al) {
            System.out.print(object + "  ");
        }
    }
}
