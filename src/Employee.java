import java.util.Scanner;

public class Employee extends Person {



    String emloyeeid ;
    String department ;
    double salary ;


    public Employee(String Employeeid, String Department, double Salary,String name, int age, int nationalid)
    {
        super( name, age,  nationalid);
        emloyeeid =Employeeid;
        department = Department;
        salary = Salary;
    }

    public void giveRaise(double percentage) {
        double Salary = salary * percentage + salary;
        System.out.println("salary after raise is  " + Salary);

    }

    @Override

   public void displayInfo() {
super.displayInfo();
        System.out.println(emloyeeid + "  " + department);
    }
}
