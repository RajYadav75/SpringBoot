package in.raj.factory;

import in.raj.sbean.*;

//factory pattern  class
public class PersonFactory {
    //public static Factory method  creating and returning One of Person(AC) subclass object
    // this  method contains factory pattern logic
    public static Person getInstance(String personType){
        Person per = null;
        if (personType.equalsIgnoreCase("employ")){
            AadharDetails details =
                    new AadharDetails(64615616l,15,234234234l);
            per = new Employ("Raj Yadav","Kanapar",details,1,"Java Dev");
        } else if (personType.equalsIgnoreCase("customer")) {
            AadharDetails details = new AadharDetails(323242l,16,23423423l);
            per = new Customer("suresh", "vizag", details,5465465.0, "35311gghh");
        } else if (personType.equalsIgnoreCase("student")) {
            AadharDetails details = new AadharDetails(6546451L,35, 35653453L);
            per = new Student("rakesh", "vizag1", details,6678, "JAVA");
        }else{
            throw new IllegalArgumentException("Invalid PersonType");
        }
        return per;
    }
}
