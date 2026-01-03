package com.example.dao;

import com.example.entity.Worker;
import com.example.entity.MineSite;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class WorkerDao {
	public class WorkerDAO {

	    public void save(Worker worker) {
	        Session session = HibernateUtil.getSessionFactory().openSession();
	        Transaction tx = session.beginTransaction();

	        session.save(worker);

	        tx.commit();
	        session.close();
	    }

	    public Worker getById(int id) {
	        Session session = HibernateUtil.getSessionFactory().openSession();
	        Worker w = session.get(Worker.class, id);
	        session.close();
	        return w;
	    }
	}
}