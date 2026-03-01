// package Collection.Hashset;

import java.util.HashSet;

public class demo {
    public static void main(String[] args) {
        HashSet hs= new HashSet();
        hs.add("A");
        hs.add("B");
        hs.add("B");
        hs.add(null);
        hs.add(null);
        hs.add(100);
        hs.add(100);
        hs.add("A");
        hs.add(false);
        System.out.println(hs);
    }
}
