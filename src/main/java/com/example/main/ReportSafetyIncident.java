package com.example.main;

import java.time.LocalDate;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.entity.Equipment;
import com.example.entity.MineSite;
import com.example.entity.SafetyIncident;
import com.example.entity.SafetyIncident.Status;
import com.example.entity.Worker;
import com.example.util.HibernateUtil;

public class ReportSafetyIncident {

    public static void execute() {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== UC9 : Report Safety Incident ===");

        System.out.print("Enter Incident ID: ");
        int incidentId = sc.nextInt();

        System.out.print("Enter Mine ID: ");
        int mineId = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Incident Date (YYYY-MM-DD): ");
        String dateInput = sc.nextLine();

        System.out.print("Enter Incident Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Severity (1 to 5): ");
        int severity = sc.nextInt();

        System.out.print("Enter Cost: ");
        double cost = sc.nextDouble();


        // 🔍 Validate severity range
        if (severity < 1 || severity > 5) {
            System.out.println("❌ Severity must be between 1 and 5.");
            sc.close();
            return;
        }

        LocalDate incidentDate = LocalDate.parse(dateInput);

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // 🔍 Validate Mine exists
        MineSite mine = session.get(MineSite.class, mineId);
        if (mine == null) {
            System.out.println("❌ Invalid Mine ID.");
            tx.rollback();
            session.close();
            sc.close();
            return;
        }

        // 🔍 Validate Equipment (if provided)
        
        // 🔍 Validate Incident ID uniqueness
        SafetyIncident existingIncident = session.get(SafetyIncident.class, incidentId);
        if (existingIncident != null) {
            System.out.println("❌ Duplicate Incident ID.");
            tx.rollback();
        } else {
            SafetyIncident incident = new SafetyIncident();
            incident.setIncidentId(incidentId);
            incident.setMineId(mineId);
            incident.setIncidentDate(incidentDate);
            incident.setType(type);
            incident.setSeverity(severity);
            incident.setCost(cost);
            incident.setStatus(Status.OPEN);

            session.save(incident);
            tx.commit();
            System.out.println("✅ Safety incident reported successfully (Status: OPEN).");
        }

    }
}