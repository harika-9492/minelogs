package com.example.dao;

import com.example.entity.ShiftLog;
import com.example.entity.MineSite;
import com.example.entity.Worker;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ShiftLogDao {

	    public void save(ShiftLog shiftLog) {
	        Session session = HibernateUtil.getSessionFactory().openSession();
	        Transaction tx = session.beginTransaction();

	        session.save(shiftLog);

	        tx.commit();
	        session.close();
	    }

	    public ShiftLog getById(int id) {
	        Session session = HibernateUtil.getSessionFactory().openSession();
	        ShiftLog sl = session.get(ShiftLog.class, id);
	        session.close();
	        return sl;
	    }
}
