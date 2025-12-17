package com.library.proj.Repositry;

import com.library.proj.Entity.FinePayment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FinePaymentRepository extends JpaRepository<FinePayment, Integer> {
}
