public class demo {
    public static void main(String[] args) {
        mythrad TH= new mythrad();
        TH.start(); // to csll run () method ,it is know as start methosd
        // TH.run();
        for(int i=0;i<5;i++)
        {
            System.out.println("Main Thread");
        }
    }
}
class mythrad extends Thread
{
    public void run()
    {
        for (int i=0;i<5;i++)
        {
            System.out.println("My Thread");
        }
    }
}
