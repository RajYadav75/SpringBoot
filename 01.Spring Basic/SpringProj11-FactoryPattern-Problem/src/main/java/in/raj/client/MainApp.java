package in.raj.client;


import in.raj.sbean.AadharDetails;
import in.raj.sbean.Employ;
import in.raj.sbean.Person;
import in.raj.sbean.Student;

public class MainApp {
    public static void main(String[] args) {
        AadharDetails details =
                new AadharDetails(3548416161L,18,9879879879L);
        Person student =
                new Student("Raj Yadav","Kanapar",details,1,"Java");
        System.out.println(student);

        System.out.println("+++++++++++++++++++++++++++++");

        AadharDetails  details1 =
                new AadharDetails(3464565461L, 31, 989999L);
        Person emp =
                new Employ("Ankita Tiwari","Harigana",details1,1,"Java Arch");
        System.out.println(emp);
    }
}
