public class inner {
    public static void main(String[] args) {
        Parrent p = new Parrent();
        Parrent.child c= p.new child();
    }
}
class Parrent{
    class child
    {
        child()
        {
            System.out.println("This is a child class inside parent class");
            System.out.println("It is ALso Know as Inner class ");
        }
    }
}
