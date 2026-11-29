package ma.enset.billingservice.service;

import ma.enset.billingservice.entities.Bill;
import ma.enset.billingservice.exceptions.BillNotFoundException;
import ma.enset.billingservice.feign.CustomerServiceRestClient;
import ma.enset.billingservice.feign.InventoryServiceRestClient;
import ma.enset.billingservice.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Component
public class BillServiceInterfaceImpl implements BillServiceInterface {

    @Autowired
    private BillRepository billRepository;
    @Autowired
    private CustomerServiceRestClient customerServiceRestClient;
    @Autowired
    private InventoryServiceRestClient inventoryServiceRestClient;

    @Override
    public List<Bill> getBills() throws BillNotFoundException {
        List<Bill> bills = billRepository.findAll();
        if(bills.isEmpty())
            throw new BillNotFoundException(String.format("There are no bills available"));
        bills.forEach(bill -> {
            bill.setCustomer(customerServiceRestClient.getCustomer(bill.getCustomerId()));
            bill.getProductItems().forEach(productItem -> {
                productItem.setProduct(inventoryServiceRestClient.getProduct(productItem.getProductId()));
            });
        });
        return bills;
    }

    @Override
    public Bill getBill(Long id) throws BillNotFoundException {
        Bill bill = billRepository.findById(id).orElseThrow(() ->
                 new BillNotFoundException(String.format("There is no bill with id %d", id)));
        bill.setCustomer(customerServiceRestClient.getCustomer(id));
        bill.getProductItems().forEach(
                productItem ->
                        productItem.setProduct(inventoryServiceRestClient.getProduct(productItem.getProductId()))
        );
        return bill;
    }

    @Override
    public List<Bill> getCustomerBills(Long id) throws BillNotFoundException {
        List<Bill> bills = billRepository.findBillsByCustomerId(id);
        if(bills.isEmpty()){
            throw new BillNotFoundException(String.format("There are no bills for customer with id %s", id));
        }
        bills.forEach(bill ->
        {   bill.setCustomer(customerServiceRestClient.getCustomer(id));
            bill.getProductItems().forEach(productItem -> {
                productItem.setProduct(inventoryServiceRestClient.getProduct(productItem.getProductId()));
            });
        });
        return bills;
    }

    @Override
    public Bill addBill(Bill bill) {
        Bill newBill = Bill.builder()
                .customerId(bill.getCustomerId())
                .billingDate(new Date())
                .productItems(bill.getProductItems())
                .customer(bill.getCustomer())
                .total(bill.getTotal())
                .build();
        return billRepository.save(newBill);
    }
}
