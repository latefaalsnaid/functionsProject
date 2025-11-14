public class Person {

    private String name = "sara";
    private int age = 25;
    private int nationalid = 1325512;


    public Person(String Name, int Age, int Nationalid) {
        name = Name;
        age = Age;
        nationalid = Nationalid;
    }


    public String get() {

        return (name + age + nationalid);
    }


    public void set(String Name, int Age, int Nationalid) {
        if (age > 18) {
            name = Name;
            age = Age;
            nationalid = Nationalid;
        } else {
            System.out.println("age not valid");
        }
    }

    public void displayInfo() {
        System.out.println(name + "  " + age + "   " + nationalid);
    }


}


