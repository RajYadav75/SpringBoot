package in.raj.controller;

import in.raj.model.Customer;
import in.raj.service.ICustomerMgmtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller("custController")
public class CustomerOperationsController {
    @Autowired
    private ICustomerMgmtService iCustomerMgmtService;

    public String processCustomer(Customer customer) throws Exception{
        String result = iCustomerMgmtService.registerCustomer(customer);
        return result;
    }
}
