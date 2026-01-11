package net.fatimaZahraNajih.billingservice.repository;

import net.fatimaZahraNajih.billingservice.entities.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository  extends JpaRepository<Bill, Long> {
}
