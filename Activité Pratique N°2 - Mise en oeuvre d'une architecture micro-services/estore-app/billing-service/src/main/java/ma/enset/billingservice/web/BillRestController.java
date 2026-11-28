package ma.enset.billingservice.web;

import ma.enset.billingservice.entities.Bill;
import ma.enset.billingservice.service.BillServiceInterface;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BillRestController {

    private BillServiceInterface billServiceInterface;

    public BillRestController(BillServiceInterface billServiceInterface){
        this.billServiceInterface = billServiceInterface;
    }

    @GetMapping("/bills")
    public List<Bill> getBills(){
        return billServiceInterface.getBills();
    }

    @GetMapping("/bills/customer")
    public List<Bill> getCustomerbills(@RequestParam("id") Long customer_id){
        return billServiceInterface.getCustomerBills(customer_id);
    }

    @GetMapping("/bills/{id}")
    public Bill getBill(@PathVariable Long id){
        return billServiceInterface.getBill(id);
    }

    @PostMapping("/bills")
    public Bill addBill(Bill bill){
        return billServiceInterface.addBill(bill);
    }

    @ExceptionHandler
    public String errorHandler(Exception ex){
        return ex.getMessage();
    }
}
