// BulkMaintenanceUpdate.java
package com.example.main;

import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.Scanner;

public class BulkMaintainance{
    

	    public static void execute(){

	        Scanner sc = new Scanner(System.in);

	        System.out.println("=== RPT12 : Bulk Maintenance Update ===");

	        System.out.print("Enter Mine ID: ");
	        int mineId = sc.nextInt();

	        Session session = HibernateUtil.getSessionFactory().openSession();
	        Transaction tx = session.beginTransaction();

	        /*
	         * HQL UPDATE (No Associations)
	         *
	         * update Equipment e
	         * set e.status = 'MAINTENANCE'
	         * where e.mineId = :mineId
	         *   and e.status = 'BROKEN'
	         */

	        String hql = "update Equipment e " +
	                "set e.status = 'MAINTENANCE' " +
	                "where e.mineId = :mineId " +
	                "and e.status = 'BROKEN'";


	        Query<?> query = session.createQuery(hql);
	        query.setParameter("mineId", mineId);

	        int updatedCount = query.executeUpdate();

	        tx.commit();

	        System.out.println("✅ Maintenance Update Completed.");
	        System.out.println("Total Equipment Updated: " + updatedCount);

	        
	    }
}