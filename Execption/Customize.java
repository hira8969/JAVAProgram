import java.util.Scanner;
public class Customize {
    public static void main(String[] args) {
        try {
            widthdrow();
        } catch (CE e) {
            System.out.println(e.getMessage());
        }
    }
    public static void widthdrow() throws CE
    {
        int bal = 100;
        int b;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Balence: ");
        b = sc.nextInt();
        if (b >= bal) {
            throw new CE("Low  Balance Plese maintain Your Account");
        } else if (b < 0) {
            throw new CE("Negative amount not allowed");
        } else {
            System.out.println("Success");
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
