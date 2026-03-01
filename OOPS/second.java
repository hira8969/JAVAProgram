
public class second {
    public static void main(String[] args) {
        Area circle= new Area(2);
        Area ractangle= new Area(5, 10);
    }
}
class Area
{
    int radious;
    int length;
    int width;
    public Area(int r)
    {
        radious=r;
        System.out.println("Area of circle is: "+(3.14*radious*radious));
    }
    public Area(int L,int w)
    {
        length=L;
        width=w;
        System.out.println("Area of Ractangle are: "+ (length*width));
    }

}
