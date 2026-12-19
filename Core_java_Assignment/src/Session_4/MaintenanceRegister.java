package Session_4;

import java.util.Scanner;

public class MaintenanceRegister {

    public static void main(String[] args) {

       
        System.out.println("===== 12 MONTHS MAINTENANCE REGISTER =====");

        int total = 0;
        int amount;

        System.out.println("Month\tAmount\tRunning Total");

        for (int month = 1; month <= 12; month++) {

            if (month <= 6) {
                amount = 1800;
            } else {
                amount = 2000;
            }

            total = total + amount;

            System.out.println(month + "\t" + amount + "\t" + total);
        }

        System.out.println("Yearly Maintenance Total: Rs." + total);


       

        System.out.println("\n===== ARREARS PAYMENT REGISTER =====");

        int arrears = 28000;
        int monthlyPayment = 2500;
        int months = 0;

        while (arrears > 0) {

            arrears = arrears - monthlyPayment;
            months++;

            System.out.println("Month " + months +
                    " | Remaining Balance: Rs." + arrears);
        }

        int overpaid = Math.abs(arrears);

        System.out.println("Total Months: " + months);
        System.out.println("Amount Overpaid: Rs." + overpaid);


       
        System.out.println("\n===== FLOOR-WISE MAINTENANCE DEMAND =====");

        int totalDemand = 0;

        for (int floor = 1; floor <= 3; floor++) {

            System.out.println("\nFloor " + floor);

            for (int flat = 1; flat <= 4; flat++) {

                int flatNumber = (floor * 100) + flat;

                // Skip vacant flats ending in 04
                if (flatNumber % 100 == 4) {
                    System.out.println("Flat " + flatNumber + " is vacant.");
                    continue;
                }

                int maintenanceAmount;

                if (floor == 3) {
                    maintenanceAmount = 2200;
                } else {
                    maintenanceAmount = 1800;
                }

                totalDemand = totalDemand + maintenanceAmount;

                System.out.println("Flat " + flatNumber +
                        " | Amount: Rs." + maintenanceAmount +
                        " | Total Demand: Rs." + totalDemand);

               
                if (totalDemand > 15000) {
                    System.out.println("Demand crossed Rs.15,000. Stopping.");
                    break;
                }
            }

           
            if (totalDemand > 15000) {
                break;
            }
        }

        System.out.println("\nFinal Total Demand: Rs." + totalDemand);


       
        System.out.println("\n===== MAINTENANCE COLLECTION =====");

        Scanner sc = new Scanner(System.in);

        int collected = 0;
        int received;

        do {

            System.out.print("Enter amount received (0 to stop): ");

            received = sc.nextInt();

            if (received > 0) {

                collected = collected + received;

                System.out.println("Running Total Collected: Rs."
                        + collected);
            }

        } while (received != 0);

        
        int pendingAmount = totalDemand - collected;

        System.out.println("\n===== FINAL COLLECTION REPORT =====");

        System.out.println("Total Demand: Rs." + totalDemand);
        System.out.println("Total Collected: Rs." + collected);
        System.out.println("Pending Amount: Rs." + pendingAmount);

        sc.close();
    }
}
