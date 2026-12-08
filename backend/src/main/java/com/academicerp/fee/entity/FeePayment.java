package com.academicerp.fee.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** One instalment paid towards a bill. */
@Entity
@Table(name = "fee_payments")
public class FeePayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bill_id", nullable = false)
    private FeeBill bill;

    @Column(name = "instalment_no", nullable = false)
    private int instalmentNo;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(name = "paid_at", nullable = false)
    private LocalDateTime paidAt;

    @Column(name = "reference_no", nullable = false, unique = true, length = 40)
    private String referenceNo;

    protected FeePayment() {
    }

    public FeePayment(FeeBill bill, int instalmentNo, BigDecimal amount,
                      LocalDateTime paidAt, String referenceNo) {
        this.bill = bill;
        this.instalmentNo = instalmentNo;
        this.amount = amount;
        this.paidAt = paidAt;
        this.referenceNo = referenceNo;
    }

    public Long getId() { return id; }
    public FeeBill getBill() { return bill; }
    public int getInstalmentNo() { return instalmentNo; }
    public BigDecimal getAmount() { return amount; }
    public LocalDateTime getPaidAt() { return paidAt; }
    public String getReferenceNo() { return referenceNo; }
}
