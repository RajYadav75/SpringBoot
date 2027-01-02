package in.raj;

import java.lang.reflect.Constructor;

public class GenericSolution {
    public static <T> T getInstance(Class<T> clazz) throws Exception{
        Constructor[] cons = clazz.getDeclaredConstructors();
        return (T) cons[0].newInstance();
    }

    public static void main(String[] args) {
        try {
            Employ emp = getInstance(Employ.class);
            System.out.println(emp);
            System.out.println("----------------");
            Customer cust = getInstance(Customer.class);
            System.out.println(cust);
            System.out.println("----------------");
            Student std = getInstance(Student.class);
            System.out.println(std);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
