import java.util.Scanner;

public class perfact {
    public static void main(String[] args) {
        int n;
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Number Here: ");
        n= sc.nextInt();
        // boolean isPer= false;
        int sum=0;
        int r=n;
        // while(n>0)
        // {
        //     int l= n%10;
        //     sum= sum+l;
        //     n=n/10;
        // }
        for(int i=1;i<r;i++)
        {
            if (r%i==0){
                sum+= i;
            }
        }
        if (r==sum)
        {
            System.out.println("Perfact Number:");
        }else{
            System.out.println("Not perfact: ");
        }
        // System.out.println(isPer);
    }
}
