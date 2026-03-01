import java.util.Scanner;

abstract class Shape
{
    final double pi=3.14;
    abstract void area();
    public void show()
    {
        System.out.println("pi =  "+ pi);
    }
}
class Cricle extends Shape
{
    void area()
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the Radious Value: ");
        int r= sc.nextInt();
        double ar= pi * r * r;
        System.out.println("Area of Cricle : "+ ar);
    }
}
class Rectangle  extends Shape
{
    public void area()
    {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Length and Breadth: ");
        int l=sc.nextInt();
        int b= sc.nextInt();
        double ar= pi*l*b;
    }
    
}


public class abstractone {
    
}

