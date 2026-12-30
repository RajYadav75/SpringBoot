package in.raj.sbean;

public class AadharDetails {
    private long aadharNo;
    private int age;
    private long phno;

    public AadharDetails(long aadharNo, int age, long phno) {
        System.out.println("AadharDetails.AadharDetails()");
        this.aadharNo = aadharNo;
        this.age = age;
        this.phno = phno;
    }

    @Override
    public String toString() {
        return "AadharDetails{" +
                "aadharNo=" + aadharNo +
                ", age=" + age +
                ", phno=" + phno +
                '}';
    }
}
