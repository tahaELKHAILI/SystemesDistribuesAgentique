package ma.enset.customerservice.mcp;

import ma.enset.customerservice.entities.Customer;
import ma.enset.customerservice.service.CustomerServiceInterface;
import org.springframework.ai.mcp.annotation.McpArg;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomerMcpController {

    private CustomerServiceInterface customerServiceInterface;

    public CustomerMcpController(CustomerServiceInterface customerServiceInterface){
        this.customerServiceInterface = customerServiceInterface;
    }

    @McpTool(description = "Get the list of all customers")
    public List<Customer> getCustomers(){
        return customerServiceInterface.getCustomers();
    }

    @McpTool(description = "Get a customer's data using their id")
    public Customer getCustomer(@McpArg(description = "This is the id of the customer you are looking to display")
                                    Long id){
        return customerServiceInterface.getCustomer(id);
    }

    @McpTool(description = "Delete a customer using his id")
    public void deleteCustomer(@McpArg(description = "This is the id of the customer you are looking to delete")
                               Long id){
        customerServiceInterface.deleteCustomer(id);
    }

    @McpTool(description = "Add a new customer")
    public Customer addCustomer(@McpArg(description = "Name of the new customer") String name,
                                @McpArg(description = "Email of the new customer") String email){
        Customer customer = new Customer(null, name, email);
        return customerServiceInterface.addCustomer(customer);
    }

    @McpTool(description = "Update an existing customer using their id")
    public Customer updateCustomer(@McpArg(description = "Id of the user you want to update") Long id,
                                   @McpArg(description = "The new name you want to assign to the user with id") String name,
                                   @McpArg(description = "The new email you want to assign to the user with id") String email){
        Customer customer = new Customer(null, name, email);
        return customerServiceInterface.updateCustomer(id, customer);
    }
}
