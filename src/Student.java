public class Student extends Person {
    String studentid;
    String major;

    public Student(String Studentid, String Major, String name, int age, int nationalId) {
        super(name, age, nationalId);

        studentid = Studentid;
        major = Major;

    }

    public void registerCourse(String courseName) {

        System.out.println(studentid +" is registered in  " + courseName);

    }

    @Override
  public void displayInfo() {
        super.displayInfo();
        System.out.println(studentid + "  " + major);
    }
}
