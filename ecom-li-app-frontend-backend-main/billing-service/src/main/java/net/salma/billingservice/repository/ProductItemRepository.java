package net.fatimaZahraNajih.billingservice.repository;

import net.fatimaZahraNajih.billingservice.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
}
