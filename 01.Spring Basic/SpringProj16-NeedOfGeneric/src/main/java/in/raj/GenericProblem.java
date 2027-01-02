package in.raj;

public class GenericProblem {

    public static Person getInstance(String type){
        if (type.equalsIgnoreCase("emp")) {
            return new Employ();
        } else if (type.equalsIgnoreCase("cust")) {
            return new Customer();
        }else {
            throw new IllegalArgumentException("Invalid Person Type");
        }
    }

    public static Object getInstance1(String type){
        if (type.equalsIgnoreCase("emp")) {
            return new Employ();
        } else if (type.equalsIgnoreCase("cust")) {
            return new Customer();
        }else {
            throw new IllegalArgumentException("Invalid Person Type");
        }
    }

    public static void main(String[] args) {
        Employ emp = (Employ) getInstance("emp");
        System.out.println(emp);
        System.out.println("-----------------------------------");
        Object obj = getInstance1("emp");
        Employ emp1 = (Employ) obj;
        System.out.println(emp1);

    }
}
