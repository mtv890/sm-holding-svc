package com.shilton.smholdingsvc.domain.holding;

import com.shilton.smholdingsvc.exception.NotFundsException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@IdClass(HoldingId.class)
public class Holding {

    @Id
    @Column(name = "user_id", nullable = false)
    private String userId;

    @Id
    @Column(name = "symbol", nullable = false)
    private String symbol;

    @Column(name = "quantity", nullable = false)
    private BigDecimal  freeQuantity;

    @Column(name = "reserved_quantity", nullable = false)
    private BigDecimal  reservedQuantity;

    public void reserve(BigDecimal amount) {
        if (freeQuantity.compareTo(amount) < 0) {
            throw new NotFundsException("Insufficient Amount of " + symbol + " to reserve");
        }
        freeQuantity = freeQuantity.subtract(amount);
        reservedQuantity = reservedQuantity.add(amount);
    }

    public void release(BigDecimal amount) {
        if (reservedQuantity.compareTo(amount) < 0) {
            throw new NotFundsException("Insufficient Amount of " + symbol + " to release");
        }
        reservedQuantity = reservedQuantity.subtract(amount);
        freeQuantity = freeQuantity.add(amount);
    }

    public void debit(BigDecimal amount) {
        if (reservedQuantity.compareTo(amount) <0 ) {
            throw new NotFundsException("Insufficient Amount of " + symbol + " to debit");
        }
        reservedQuantity = reservedQuantity.subtract(amount);
    }

    public void credit(BigDecimal amount) {
        freeQuantity = freeQuantity.add(amount);
    }

}
