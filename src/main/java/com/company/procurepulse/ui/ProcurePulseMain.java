package com.company.procurepulse.ui;

import com.company.procurepulse.config.HibernateUtil;
import com.company.procurepulse.entity.*;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ProcurePulseMain {

    public static void main(String[] args) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Department d = new Department();
            d.setDeptCode("CSE");
            d.setName("Computer Science");
            d.setYearlyBudget(new BigDecimal("2500000"));
            session.persist(d);

            Employee e = new Employee();
            e.setEmpCode("EMP101");
            e.setName("Ravi Kumar");
            e.setEmail("ravi@company.com");
            e.setDepartment(d);
            session.persist(e);

            Vendor v = new Vendor();
            v.setVendorCode("VEN001");
            v.setName("Sri Supplies");
            v.setStatus("ACTIVE");
            v.setCreatedOn(LocalDate.now());
            session.persist(v);

            Invoice inv = new Invoice();
            inv.setInvoiceNo("INV-001");
            inv.setVendor(v);
            inv.setDepartment(d);
            inv.setCreatedBy(e);
            inv.setAmount(new BigDecimal("120000"));
            inv.setTaxAmount(new BigDecimal("21600"));
            inv.setInvoiceDate(LocalDate.now());
            inv.setDueDate(LocalDate.now().plusDays(30));
            inv.setStatus("DRAFT");

            InvoiceLine line = new InvoiceLine();
            line.setItemName("Router");
            line.setQty(2);
            line.setUnitPrice(new BigDecimal("25000"));
            line.setLineTotal(new BigDecimal("50000"));
            line.setInvoice(inv);
            inv.getLines().add(line);

            session.persist(inv);

            Payment p = new Payment();
            p.setInvoice(inv);
            p.setPaidAmount(new BigDecimal("50000"));
            p.setPaidOn(LocalDateTime.now());
            p.setMode("UPI");
            p.setReferenceNo("TXN001");
            session.persist(p);

            AuditLog log = new AuditLog();
            log.setEntityName("Invoice");
            log.setEntityId(1L);
            log.setAction("CREATED");
            log.setActor("ADMIN");
            log.setAtTime(LocalDateTime.now());
            log.setRemarks("Inserted successfully");
            session.persist(log);

            tx.commit();
            System.out.println("✅ PROGRAM EXECUTED SUCCESSFULLY");

        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            ex.printStackTrace();
        }
    }
}
