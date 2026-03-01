public class interface1 {
    public static void main(String[] args) {
        child c= new child();
        c.show();
        c.print();

    }
}
interface A 
{
    void show();
}
interface B extends A 
{
    void show();
    void print();
}
class child implements B ,A
{
    public void show()
    {
        System.out.println("It is method of class A: ");
    }
    public void print()
    {
        System.out.println("it is class B");
    }
}
