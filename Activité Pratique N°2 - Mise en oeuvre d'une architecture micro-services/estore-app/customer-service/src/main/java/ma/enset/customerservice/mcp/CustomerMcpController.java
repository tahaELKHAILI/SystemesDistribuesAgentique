package ma.enset.customerservice.mcp;

import ma.enset.customerservice.entities.Customer;
import ma.enset.customerservice.service.CustomerServiceInterface;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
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
    public Customer getCustomer(@McpToolParam(description = "This is the id of the customer you are looking to display")
                                    Long id){
        return customerServiceInterface.getCustomer(id);
    }

    @McpTool(description = "Delete a customer using his id")
    public void deleteCustomer(@McpToolParam(description = "This is the id of the customer you are looking to delete")
                               Long id){
        customerServiceInterface.deleteCustomer(id);
    }

    @McpTool(description = "Add a new customer")
    public Customer addCustomer(@McpToolParam(description = "Name of the new customer") String name,
                                @McpToolParam(description = "Email of the new customer") String email){
        Customer customer = new Customer(null, name, email);
        return customerServiceInterface.addCustomer(customer);
    }

    @McpTool(description = "Update an existing customer using their id")
    public Customer updateCustomer(@McpToolParam(description = "Id of the user you want to update") Long id,
                                   @McpToolParam(description = "The new name you want to assign to the user with id",
                                   required = false) String name,
                                   @McpToolParam(description = "The new email you want to assign to the user with id",
                                   required = false) String email){
        Customer customer = new Customer(null, name, email);
        return customerServiceInterface.updateCustomer(id, customer);
    }
}
