package com.example.dao;

import com.example.entity.SafetyIncident;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class SafetyIncidentDao {

	    public void save(SafetyIncident si) {
	        Session session = HibernateUtil.getSessionFactory().openSession();
	        Transaction tx = session.beginTransaction();

	        session.save(si);

	        tx.commit();
	        session.close();
	    }

	    public SafetyIncident getById(int id) {
	        Session session = HibernateUtil.getSessionFactory().openSession();
	        SafetyIncident si = session.get(SafetyIncident.class, id);
	        session.close();
	        return si;
	    }
	}