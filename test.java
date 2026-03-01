
// import mypackage.java ;
// import Calculate.*;
// import Calculate.Aritmetic.bitwise;
import Calculate.Factorial.*;
import Calculate.Fibonacci.fibo;
public class test {
    public static void main(String[] args) {
        fact f= new fact();
        int res= f.factorial(5);
        System.out.println("Factorial of 5 is: " + res);
        fibo n= new fibo();
        n.fin(10);
        
    }
}
