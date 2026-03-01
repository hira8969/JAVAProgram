

public class inhritance {
    public static void main(String[] args) {
        car c= new car();
        c.display();
        System.out.println("--------------------");
        Bus b= new Bus();
        b.display();
    }
}
class vechile
{
    String Brand;
    int speed;
}
class car extends vechile
{
    int seat;
    public car()
    {
        seat=5;
        Brand="BMW";
        speed= 90;
       
    }
    public void display()
    {
         System.out.println("Brand of Car is: "+ Brand);
         System.out.println("Seat is Present Car :" + Brand+ " is : "+ seat+ "  Seats!");
         System.out.println("Speed of  "+ Brand+ " is : "+ speed + "km/h");
    }
}
class Bus extends vechile
{
    int seat;
    public Bus()
    {
        seat=50;
        Brand="Amar Jyoti";
        speed=110;
    }
    public void display()
    {
        System.out.println("Name of BUs : "+ Brand);
        System.out.println("Seat is Present in Bus : "+ seat+ " Seats!");
        System.out.println("Speed of Bus : "+ speed+ "Km/h");
    }
}