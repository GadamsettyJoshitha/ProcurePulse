package com.company.procurepulse.dao;

import org.hibernate.Session;
import com.company.procurepulse.entity.Vendor;

public class VendorDAO {

    public void save(Vendor v, Session s) {
        s.persist(v);
    }
}
