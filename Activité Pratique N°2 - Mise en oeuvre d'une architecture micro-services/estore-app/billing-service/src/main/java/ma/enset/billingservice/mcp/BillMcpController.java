package ma.enset.billingservice.mcp;

import ma.enset.billingservice.entities.Bill;
import ma.enset.billingservice.service.BillServiceInterface;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BillMcpController {

    private BillServiceInterface billServiceInterface;

    public BillMcpController(BillServiceInterface billServiceInterface){
        this.billServiceInterface = billServiceInterface;
    }

    @McpTool(description = "List all available bills")
    public List<Bill> getBills(){
        return billServiceInterface.getBills();
    }

    @McpTool(description = "Get the bill associated with the id")
    public Bill getBill(@McpToolParam(description = "This is the id of the bill to find") Long id){
        return billServiceInterface.getBill(id);
    }

    @McpTool(description = "Get the bills associated with the customer with id")
    public List<Bill> getCustomerBills(@McpToolParam(description = "this is the id of the customer associated with the bills")
                                           Long id){
        return billServiceInterface.getCustomerBills(id);
    }
}
