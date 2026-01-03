// MonthlyProductionRanking.java
package com.example.main;

import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;
import java.util.List;
import java.util.Scanner;

public class MonthlyProductionRanking {
    
	public static void execute() {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== RPT1 : Monthly Production Ranking ===");

        System.out.print("Enter Month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter Year (YYYY): ");
        int year = sc.nextInt();

        Session session = HibernateUtil.getSessionFactory().openSession();

        /*
         * HQL (No Associations)
         * select p.mineId, sum(p.tonnes)
         * from ProductionLog p
         * where month(p.logDate)=:m and year(p.logDate)=:y
         * group by p.mineId
         * order by sum(p.tonnes) desc
         */

        String hql = """
            select p.mineId, sum(p.tonnes)
            from ProductionLog p
            where month(p.logDate) = :m and year(p.logDate) = :y
            group by p.mineId
            order by sum(p.tonnes) desc
        """;

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("m", month);
        query.setParameter("y", year);

        List<Object[]> results = query.list();

        System.out.println("\n--- Mine Leaderboard ---");
        System.out.println("Mine ID | Total Tonnes");

        for (Object[] row : results) {
            Integer mineId = (Integer) row[0];
            Double totalTonnes = (Double) row[1];

            System.out.println(mineId + "      | " + totalTonnes);
        }

    }
}