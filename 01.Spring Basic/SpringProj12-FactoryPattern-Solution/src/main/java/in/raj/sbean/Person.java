package in.raj.sbean;

public abstract class Person {
    private String name;
    private String address;
    private AadharDetails aadhar;

    public Person(String name, String address, AadharDetails aadhar) {
        this.name = name;
        this.address = address;
        this.aadhar = aadhar;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", aadhar=" + aadhar +
                '}';
    }
}
