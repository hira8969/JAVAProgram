import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter number here");
        int num= sc.nextInt();
        int real= num;
        int sum= 0;
        int rev=0;
        while(num>0)
        {
            int r= num%10;
            sum= sum+( r*r*r) ;
            num=num/10;
        }
        if(sum==real)
        {
            System.out.println( real+"  NUmber is Armstrong");
        }
        else
        {
            System.out.println( real+"  NUmber is Not Armstrong");
        }
        
        palindrome ob= new palindrome();

    }

}
class palindrome{
    palindrome()
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter number here: ");
        int n= sc.nextInt();
        int r= n;
        int rev=0;
        while(n>0)
        {
            int l= n%10;
            rev= (rev*10)+ l;
            n=n/10;
        }
        if(r==rev)
        {
            System.out.println(r+ " is Palindrome number");
        }
        else
        {
            System.out.println(r+ " is not Palindrome number");

        }
    }
}
