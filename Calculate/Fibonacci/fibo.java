package Calculate.Fibonacci;

public class fibo {
    public void fin(int n)
    {
        int a=0;
        int b= 1;
        if(n < 0) {
            System.out.println("Please enter a positive number.");
            return;
        }
        System.out.print("Fibonacci series up to " + n + ": ");
        for(int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
    }
}
