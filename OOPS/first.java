
public class first {
    public static void main(String[] args) {
         Student obj1= new Student(123,"BCA",'B', "Hiralal",1234567890);
         Student obj2= new Student(71,"BCA",'B',"Sanjiv",1234567890);
         Student obj3= new Student(90,"BCA",'B',"Ankesh",124567890);
    }
}
class Student
{
    int Rollno;
    String Branch;
    char Sec;
    long num;
    String name;
    public Student(int Rollno, String Branch, char Sec,String name,long num)
    {
        Rollno = Rollno;
        Branch = Branch;
        Sec = Sec;
        //  num = num;
        name=name;
        num=num;
        System.out.println("Name is :"+name );
        System.out.println("Roll No is : "+Rollno);
        System.out.println("Branch is : "+Branch);
        System.out.println("Sec is :"+ Sec);
        System.out.println("Mobile number is :"+ num);
        System.out.println( "----------");
        // System.out.println("Mobile number is: "+ num);
    }
} 
