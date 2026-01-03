package com.example.dao;

import com.example.entity.ProductionLog;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductionLogDao {

	    public void save(ProductionLog pl) {
	        Session session = HibernateUtil.getSessionFactory().openSession();
	        Transaction tx = session.beginTransaction();

	        session.save(pl);

	        tx.commit();
	        session.close();
	    }

	    public ProductionLog getById(int id) {
	        Session session = HibernateUtil.getSessionFactory().openSession();
	        ProductionLog pl = session.get(ProductionLog.class, id);
	        session.close();
	        return pl;
	    }
	}