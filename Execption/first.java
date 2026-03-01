public class first {
    public static void main(String[] args) {
       int i=10;
       int j=0;
       System.out.println("Hello ");

       try{
          System.out.println(i/j); 
       }
       catch(Exception e)
       {
        System.out.println("Second Value can not Zero");
        System.out.println(e);
       }
    //    System.out.println(i/j); 
    //    System.out.println("Hello ");
    }
}
