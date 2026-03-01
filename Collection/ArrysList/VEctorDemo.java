// package Collection.ArrysList;

import java.util.Scanner;
import java.util.Vector;

public class VEctorDemo {
    public static void main(String[] args) {
        Vector v= new Vector();
        Scanner sc= new Scanner(System.in);
        System.out.println(v.size());
        System.out.println(v.capacity());
        for(int i=0;i<10;i++)
        {
            v.add(i);
        }
        v.add(20);
        v.add(20);
         System.out.println(v.size());
        System.out.println(v.capacity());
        System.out.println(v);
    }
}
