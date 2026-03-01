import java.util.Scanner;

public class sumofdigit {
    public static void main(String[] args) {
        int n;
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter number: ");
        n= sc.nextInt();
        int sum=0;
        while(n>0)
        {
            int l= n%10;
            sum= sum+l;
            n=n/10;
        }
        System.out.println("Sum of Digit: "+sum);
    }
}
