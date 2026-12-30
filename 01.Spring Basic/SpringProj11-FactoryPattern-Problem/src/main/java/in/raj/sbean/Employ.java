package in.raj.sbean;

public class Employ extends Person{
    private  int  empid;
    private  String desg;

    public Employ(String name, String address, AadharDetails aadhar, int empid, String desg) {
        super(name, address, aadhar);
        System.out.println("Employ - 5 Param Constructor");
        this.empid = empid;
        this.desg = desg;
    }
    @Override
    public String toString() {
        return "Employee [empid=" + empid + ", desg=" + desg + "]--->"+super.toString();
    }
}
