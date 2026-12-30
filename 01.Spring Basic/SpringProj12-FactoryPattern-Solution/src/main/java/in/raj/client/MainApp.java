package in.raj.client;


import in.raj.factory.PersonFactory;
import in.raj.sbean.AadharDetails;
import in.raj.sbean.Employ;
import in.raj.sbean.Person;
import in.raj.sbean.Student;

public class MainApp {
    public static void main(String[] args) {
        Person employ = PersonFactory.getInstance("employ");
        System.out.println(employ);
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        Person customer = PersonFactory.getInstance("customer");
        System.out.println(customer);
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        Person student = PersonFactory.getInstance("student");
        System.out.println(student);
    }
}
