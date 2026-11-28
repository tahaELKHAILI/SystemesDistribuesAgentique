package ma.enset.billingservice.service;

import ma.enset.billingservice.entities.Bill;

import java.util.List;

public interface BillServiceInterface {
    public List<Bill> getBills();
    public Bill getBill(Long id);
    public List<Bill> getCustomerBills(Long id);
    public Bill addBill(Bill bill);
}
