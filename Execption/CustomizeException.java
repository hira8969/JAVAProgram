import java.util.Scanner;

public class CustomizeException {
    public static void main(String[] args) {
        int age;
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the Age: ");
        age= sc.nextInt();
        if(age <18)
        {
            throw new TooYoungException("You Are too Young for Marriage");
        }
        else if (age>60)
        {
            throw new TooOldException("You Are Expired"); 
        }
        else 
        {
            System.out.println("Congratulation You r Ready for Marrige");
        }
    }
}
class TooYoungException extends RuntimeException
{
    TooYoungException(String s)
    {
        super(s);
    }
}
class TooOldException extends RuntimeException
{
    TooOldException(String s)
    {
        super(s);
    }
}
