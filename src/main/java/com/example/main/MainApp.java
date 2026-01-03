// MainApp.java
package com.example.main;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MINEOPS LITE MENU =====");
            System.out.println("=== CRUD Operations ===");
            System.out.println("1. Register Mine Site");
            System.out.println("2. Update Mine Status");
            System.out.println("3. Register Equipment");
            System.out.println("4. Transfer Equipment");
            System.out.println("5. Register Worker");
            System.out.println("6. Create Shift Log");
            System.out.println("7. Record Daily Production");
            System.out.println("8. Record Equipment Usage");
            System.out.println("9. Report Safety Incident");
            System.out.println("10. Close Safety Incident");
            System.out.println("\n=== HQL Reports ===");
            System.out.println("11. Monthly Production Ranking");
            System.out.println("12. Production with Mine Names");
            System.out.println("13. Grade Quality Leaderboard");
            System.out.println("14. High-Volume Mines");
            System.out.println("15. Safety Severity Heatmap");
            System.out.println("16. Open Incidents Queue");
            System.out.println("17. Top Incident Cost Hotspots");
            System.out.println("18. Equipment Breakdown Leaderboard");
            System.out.println("19. Downtime Hours Leaderboard");
            System.out.println("20. Equipment Names with Breakdown Count");
            System.out.println("21. Latest Incidents with Paging");
            System.out.println("22. Bulk Maintenance Update");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    new RegisterMineSite().execute();
                    break;
                case 2:
                    new UpdateMineStatus().execute();
                    break;
                case 3:
                    new RegisterEquipment().execute();
                    break;
                case 4:
                    new TransferEquipment().execute();
                    break;
                case 5:
                    new RegisterWorker().execute();
                    break;
                case 6:
                    new CreateShiftLog().execute();
                    break;
                case 7:
                    new RecordProduction().execute();
                    break;
                case 8:
                    new RecordEquipmentUsage().execute();
                    break;
                case 9:
                    new ReportSafetyIncident().execute();
                    break;
                case 10:
                    new CloseSafetyIncident().execute();
                    break;
                case 11:
                    new MonthlyProductionRanking().execute();
                    break;
                case 12:
                    new ProductionWithMineNames().execute();
                    break;
                case 13:
                    new GradeQualityLeaderboard().execute();
                    break;
                case 14:
                    new HighVolumeMines().execute();
                    break;
                case 15:
                    new SafetySeverityHeatmap().execute();
                    break;
                case 16:
                    new OpenIncidentsQueue().execute();
                    break;
                case 17:
                    new TopIncidentCostHotspots().execute();
                    break;
                case 18:
                    new EquipmentBreakdownLeaderboard().execute();
                    break;
                case 19:
                    new DowntimeHoursLeaderboard().execute();
                    break;
                case 20:
                    new EquipmentNames().execute();
                    break;
                case 21:
                    new LatestIncidents().execute();
                    break;
                case 22:
                    new BulkMaintainance().execute();
                    break;
                case 0:
                    System.out.println("Exiting MineOps Lite...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}