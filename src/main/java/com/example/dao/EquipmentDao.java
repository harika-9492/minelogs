package com.example.dao;
//2400031903
import com.example.entity.Equipment;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.example.entity.Equipment;
import com.example.util.HibernateUtil;

public class EquipmentDao {

    public void save(Equipment equipment) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(equipment);

        tx.commit();
        session.close();
    }

    public Equipment getById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Equipment eq = session.get(Equipment.class, id);
        session.close();
        return eq;
    }
}