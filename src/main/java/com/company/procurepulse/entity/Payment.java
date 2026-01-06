package com.company.procurepulse.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoice invoice;

    @Column(name = "paid_amount", nullable = false)
    private BigDecimal paidAmount;

    @Column(name = "paid_on", nullable = false)
    private LocalDateTime paidOn;

    @Column(name = "mode", nullable = false)
    private String mode;

    @Column(name = "reference_no")
    private String referenceNo;

    public void setInvoice(Invoice invoice) { this.invoice = invoice; }
    public void setPaidAmount(BigDecimal paidAmount) { this.paidAmount = paidAmount; }
    public void setPaidOn(LocalDateTime paidOn) { this.paidOn = paidOn; }
    public void setMode(String mode) { this.mode = mode; }
    public void setReferenceNo(String referenceNo) { this.referenceNo = referenceNo; }
}
