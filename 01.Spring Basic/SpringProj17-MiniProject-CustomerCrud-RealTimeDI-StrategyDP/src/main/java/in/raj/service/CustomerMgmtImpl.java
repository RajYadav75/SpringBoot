package in.raj.service;

import in.raj.dao.ICustomerDAO;
import in.raj.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("custService")
public class CustomerMgmtImpl implements ICustomerMgmtService{
    @Autowired
    private ICustomerDAO custDAO;
    @Override
    public String registerCustomer(Customer customer) throws Exception {
        //calculate  discount,  final amount
        double discountAmount=(customer.getBillAmount()*(customer.getDiscount()/100.0));
        double finalAmount=customer.getBillAmount()-discountAmount;
        // set final amount to Model class object
        customer.setFinalAmount(finalAmount);
        //use DAO
        int count=custDAO.insert(customer);
        return count==0?"Customer registration failed":"Customer Registered having BillAmount::"+customer.getBillAmount()+" Discount Amount::"+discountAmount+" final Amount::"+finalAmount;
    }
}
