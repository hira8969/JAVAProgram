// public package Filehanding;

import java.io.File;
import java.io.IOException;

class filedemo {
public static void main(String[] args)throws IOException
{
    File f= new File("demo.txt");
    System.out.println(f.exists());  // return false because file is not present 
    f.createNewFile();  //create new file 
    System.out.println(f.exists());   
}
    
}