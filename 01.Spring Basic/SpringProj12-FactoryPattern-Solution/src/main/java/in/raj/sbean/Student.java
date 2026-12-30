package in.raj.sbean;

public class Student extends Person {
    private int stdId;
    private String course;

    public Student(String name, String address, AadharDetails aadhar, int stdId, String course) {
        super(name, address, aadhar);
        System.out.println("Student 5-param Constructor");
        this.stdId = stdId;
        this.course = course;
    }

    @Override
    public String toString() {
        return "Student{" +
                "stdId=" + stdId +
                ", course='" + course + '\'' +
                '}' + super.toString();
    }
}
