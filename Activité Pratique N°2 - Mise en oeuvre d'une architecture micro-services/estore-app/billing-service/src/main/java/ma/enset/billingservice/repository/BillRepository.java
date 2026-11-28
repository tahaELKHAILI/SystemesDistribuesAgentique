package ma.enset.billingservice.repository;

import ma.enset.billingservice.entities.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BillRepository extends JpaRepository<Bill, Long> {
    public List<Bill> findBillsByCustomerId(Long id);
}
