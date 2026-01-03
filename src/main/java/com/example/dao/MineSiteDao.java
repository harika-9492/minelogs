package com.example.dao;

import com.example.entity.MineSite;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class MineSiteDao {

	    public void save(MineSite mineSite) {
	        Session session = HibernateUtil.getSessionFactory().openSession();
	        Transaction tx = session.beginTransaction();

	        session.save(mineSite);

	        tx.commit();
	        session.close();
	    }

	    public MineSite getById(int id) {
	        Session session = HibernateUtil.getSessionFactory().openSession();
	        MineSite ms = session.get(MineSite.class, id);
	        session.close();
	        return ms;
	    }

	    public void delete(int id) {
	        Session session = HibernateUtil.getSessionFactory().openSession();
	        Transaction tx = session.beginTransaction();

	        MineSite ms = session.get(MineSite.class, id);
	        if (ms != null) {
	            session.delete(ms);
	        }

	        tx.commit();
	        session.close();
	    }
	}