package com.ps021.fine.repository;




import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ps021.fine.entity.Fine;

public interface FineRepository extends JpaRepository<Fine, Long> {

    List<Fine> findByUserId(Long userId);

    List<Fine> findByPaymentStatus(String paymentStatus);

}
