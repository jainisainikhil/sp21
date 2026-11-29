package com.ps021.fine.entity;




import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "fine_tab")
public class Fine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Long circulationId;

    private int overdueDays;

    private BigDecimal fineAmount;

    private String paymentStatus;

    private LocalDate fineDate;

    public Fine() {
    }

    public Fine(Long id, Long userId, Long circulationId,
                int overdueDays, BigDecimal fineAmount,
                String paymentStatus, LocalDate fineDate) {
        this.id = id;
        this.userId = userId;
        this.circulationId = circulationId;
        this.overdueDays = overdueDays;
        this.fineAmount = fineAmount;
        this.paymentStatus = paymentStatus;
        this.fineDate = fineDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getCirculationId() {
        return circulationId;
    }

    public void setCirculationId(Long circulationId) {
        this.circulationId = circulationId;
    }

    public int getOverdueDays() {
        return overdueDays;
    }

    public void setOverdueDays(int overdueDays) {
        this.overdueDays = overdueDays;
    }

    public BigDecimal getFineAmount() {
        return fineAmount;
    }

    public void setFineAmount(BigDecimal fineAmount) {
        this.fineAmount = fineAmount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDate getFineDate() {
        return fineDate;
    }

    public void setFineDate(LocalDate fineDate) {
        this.fineDate = fineDate;
    }
}
