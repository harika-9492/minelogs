package com.example.dao;

import com.example.entity.EquipmentUsage;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class EquipmentUsageDao {

	    public void save(EquipmentUsage eu) {
	        Session session = HibernateUtil.getSessionFactory().openSession();
	        Transaction tx = session.beginTransaction();

	        session.save(eu);

	        tx.commit();
	        session.close();
	    }

	    public EquipmentUsage getById(int id) {
	        Session session = HibernateUtil.getSessionFactory().openSession();
	        EquipmentUsage eu = session.get(EquipmentUsage.class, id);
	        session.close();
	        return eu;
	    }
	}