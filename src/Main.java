import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Student student1 = new Student("122", "cs", "latefa", 32, 231487);
        BankAccount bankAccount1 = new BankAccount("15544", "tasneem", 22445, 12355);
        Employee employee1 = new Employee("latefa", "engineer", 125.5, "hgfs", 25, 6472);
        student1.displayInfo();
        bankAccount1.displayInfo();
        employee1.displayInfo();
        employee1.giveRaise(0.25);
        student1.registerCourse("qa");
        bankAccount1.deposite(145.5);
        bankAccount1.withdraw(15.5);
        bankAccount1.withdrow(100.0, 0.15);
        Person person = new Person("yara", 25, 25458);
        person.displayInfo();


    }
}
