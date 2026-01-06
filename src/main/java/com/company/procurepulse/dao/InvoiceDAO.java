package com.company.procurepulse.dao;

import org.hibernate.Session;
import com.company.procurepulse.entity.Invoice;

public class InvoiceDAO {

    public Invoice findByNo(String no, Session s) {
        return s.createQuery(
            "from Invoice i where i.invoiceNo = :no",
            Invoice.class)
            .setParameter("no", no)
            .uniqueResult();
    }
}
