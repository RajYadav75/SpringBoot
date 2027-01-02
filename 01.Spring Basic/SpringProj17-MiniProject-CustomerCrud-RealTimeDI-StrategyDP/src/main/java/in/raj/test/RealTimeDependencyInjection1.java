package in.raj.test;

import in.raj.controller.CustomerOperationsController;
import in.raj.model.Customer;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.sql.SQLException;
import java.util.Scanner;

public class RealTimeDependencyInjection1 {
    public static void main(String[] args) {
        //read input values from end user
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Customer Name :: ");
        String name = scanner.nextLine();
        System.out.println("Enter Customer Address :: ");
        String address = scanner.nextLine();
        System.out.println("Enter Customer Bill Amount :: ");
        double billAmt = scanner.nextDouble();
        System.out.println("Enter Customer Discount Percentage :: ");
        double discount = scanner.nextDouble();

        //Create Customer Class Object
        Customer customer = new Customer();
        customer.setCname(name);
        customer.setCaddrs(address);
        customer.setBillAmount(billAmt);
        customer.setDiscount(discount);

        try (
                //Create IOC Container
                ClassPathXmlApplicationContext context =
                        new ClassPathXmlApplicationContext("applicationContext.xml");
                ){
            //get Controller class object from  the IOC container  (dependency lookup)
            CustomerOperationsController controller = context.getBean("custController", CustomerOperationsController.class);

            // Invoke the business Method
            String result = controller.processCustomer(customer);
            System.out.println(result);
        }catch(SQLException se) {
            if(se.getErrorCode()==12899)  //SQLError code
                System.out.println("Problem with column size");
            else {
                System.out.println("One or another Db problem");
            }
        }
        catch(Exception e) {
            System.out.println("non Db problem");
        }
        System.out.println(System.getProperties());
    }
}
