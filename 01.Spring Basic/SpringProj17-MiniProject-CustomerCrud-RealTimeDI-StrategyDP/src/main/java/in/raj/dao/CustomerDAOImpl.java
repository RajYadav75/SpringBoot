package in.raj.dao;

import in.raj.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Repository("custDAO")
public class CustomerDAOImpl implements ICustomerDAO{
    public static final String CUSTOMER_INFO_INSERT_QUERY =
            "INSERT INTO SPRING_CUSTOMER_INFO VALUES(CNO_SEQUENCE.NEXTVAL,?,?,?,?,?)";
    @Autowired
    private DataSource ds;
    @Override
    public int insert(Customer customer) throws Exception {
        int count = 0;
        try(Connection con = ds.getConnection();
            PreparedStatement ps = con.prepareStatement(CUSTOMER_INFO_INSERT_QUERY);) {
//            Set value to query param
            ps.setString(1,customer.getCname());
            ps.setString(2, customer.getCaddrs());
            ps.setDouble(3, customer.getBillAmount());
            ps.setDouble(4, customer.getDiscount());
            ps.setDouble(5, customer.getFinalAmount());
//            Execute the SQL QUERY
            count = ps.executeUpdate();
        }catch(SQLException se) {
            se.printStackTrace();
            throw se;  //exception rethrowing for exception propagation

        }
        catch(Exception e) {
            e.printStackTrace();
            throw e; //exception rethrowing for exception propagation
        }
        return count;
    }
}
