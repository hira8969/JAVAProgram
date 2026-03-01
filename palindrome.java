import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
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
