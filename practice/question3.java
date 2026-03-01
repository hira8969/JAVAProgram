
import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
        Cricle c= new Cricle();
        c.area();
        System.out.println("----------------------");
        Rectangle r= new Rectangle();
        r.area();
    }
}
interface Shape {
     void area();

}
class Cricle implements Shape
{
    int Radious;
    double pi= 3.14;
    Cricle()
    {
         Radious=5;
    }
    public void area()
    {
        double A= pi * Radious*Radious;
        System.out.println("Area of Cricle is: "+ A);
    }
}
class Rectangle implements Shape
{
    int Length;
    int Breadth;
    Scanner sc= new Scanner(System.in);
    Rectangle()
    {
        System.out.print("Enter the length of Rectangle: ");
        Length= sc.nextInt();
        System.out.print(("Enter the Breadth of Rectangle: "));
        Breadth= sc.nextInt();
    }
    public void area()
    {
        int A= Length* Breadth;
        System.out.println("Area of Rectangle  are: "+ A);
    }
}
