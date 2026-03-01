public class practice {
    public static void main(String[] args) {
        name obj= new name();
    }
}
class lib 
{
    int bookId= 123;
    String bookName= "JAVA Programming";

}
class name extends lib 
{
    int reg= 123;
    String name=" Hira";
    name()
    {   
        System.out.println("Student name is: "+ name);
        System.out.println("Student RegNo is:- "+ reg);
        System.out.println("Student Issue Book name:- "+ bookName);
        System.out.println("Book Id is :"+ bookId);
    }

}
