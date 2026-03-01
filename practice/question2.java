// package practice;

public class question2 {
    public static void main(String[] args) {
        develoer d = new develoer();
        d.CalBoun();
        d.display();
        System.out.println("--------------------------");
        manager m= new manager();
        m.CalBoun();
        m.display();
    }
}

abstract class employee {
    String name;
    double salary;
    abstract void CalBoun();
}

class develoer extends employee {
    double toalSalary;
    

    develoer() {
        name = "hira";
        salary = 20000;
    }

    void CalBoun() {
        toalSalary = salary + (salary * 10 / 100);
    }

    void display() {
        System.out.println("Developer  name is: "+ name);
        System.out.println("Developer Maonthly Salary is: "+ salary);
        System.out.println( "After Adding Bonus Salary is: "+ toalSalary);
    }
}
class manager extends employee
{
    double toalSalary;

    manager()
    {
        name="Diamond";
        salary=5000.0;
    }
    void CalBoun()
    {
        toalSalary= salary+ (salary * 8/100);
    }
    void display()
    {
        System.out.println("Manager name is: "+ name);
        System.out.println("Manager Maonthly Salary is: "+ salary);
        System.out.println("After Adding Bonus Salary is: "+ toalSalary);
    }
}
