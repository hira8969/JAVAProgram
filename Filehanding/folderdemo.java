// package Filehanding;

import java.io.File;
import java.io.IOException;

public class folderdemo {
    public static void main(String[] args) throws IOException
    {
        File f= new File("Demo");
        System.out.println(f.exists());
        f.mkdirs();
        System.out.println(f.exists());
    }
}
