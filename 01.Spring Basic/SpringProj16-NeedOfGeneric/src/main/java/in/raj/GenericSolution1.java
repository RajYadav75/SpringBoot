package in.raj;

import java.lang.reflect.Constructor;

public class GenericSolution1 {
    public static <T extends Person> T getInstance1(Class<T> tClass) throws Exception{
        Constructor[] cons = tClass.getDeclaredConstructors();
        return (T) cons[0].newInstance();
    }

    public static void main(String[] args) {
        try {
            Employ emp = getInstance1(Employ.class);
            System.out.println(emp);
            System.out.println("----------------------");
            Customer cust = getInstance1(Customer.class);
            System.out.println(cust);
            System.out.println("---------------------------");
           /* Student std = getInstance1(Student.class);
            System.out.println(std);*/ //Gives Error
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
