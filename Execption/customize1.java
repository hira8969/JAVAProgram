import java.util.Scanner;

public class customize1 {
    public static void main(String[] args) {
        ATM a= new ATM();
        // a.widthdrow();
        try{
            a.widthdrow();
        }
        catch(CE c)
        {
            System.out.println(c.getMessage());
        }
    }
}
class ATM 
{
    public static void widthdrow() throws CE
    {
        int bal = 100;
        int b;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Balence: ");
        b = sc.nextInt();
        try{
            if (b >= bal) {
                throw new CE("Low  Balance Plese maintain Your Account");
            } else if (b < 0) {
                throw new CE("Negative amount not allowed");
            } else {
                System.out.println("Success");
            } 
        } 
        
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}
class CE extends Exception
{
    CE(String s)
    {
        super(s);
    }
}