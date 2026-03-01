// packaStringge encapulation;

public class forst {
    public static void main(String[] args) {
        student obj= new student();
        obj.name="Hira";
        // obj.age=19;
        obj.rollnumber=123;
        obj.setAge(19);
        System.out.println(obj.name);
        System.out.println(obj.GatAge());
    }
    
}
class student
{
    String name;
    private int age;
    int rollnumber;
    public void setAge(int x)
    {
        if(x<0)
        {
            // x=0;
            System.out.println("Invalid Age ");
        }
        
        age=x;
    }
    public int GatAge()
    {
        return this.age;
    }
}
class BankAccount
{
    private long AcNUmber;
    private double balance;
    public void deposit(double ammount)
    {
        // this.balance= ammount;
        if(ammount>0)
        {
            balance+= ammount;
            System.out.println("Deposited Ammount is: "+ ammount);
        }
        else{
            System.out.println("Invalid Deposit Amount: ");
        }
    }
}