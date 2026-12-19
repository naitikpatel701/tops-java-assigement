package Session_3;

public class ElectricityBill {

    public static void main(String[] args) {

        
        String consumerName = "Naitik Patel";
        int units = 80;
        char category = 'H';
        boolean summer = false;
        boolean paidWithinDue = true;

       
        double energyCharge;

        if (units <= 100) {
            energyCharge = units * 3.00;
        }
        else if (units <= 250) {
            energyCharge = (100 * 3.00)
                         + (units - 100) * 4.60;
        }
        else {
            energyCharge = (100 * 3.00)
                         + (150 * 4.60)
                         + (units - 250) * 6.80;
        }

       
        double fixedCharge;

        switch (category) {

            case 'H':
                fixedCharge = 30;
                break;

            case 'S':
                fixedCharge = 90;
                break;

            case 'F':
                fixedCharge = 250;
                break;

            default:
                System.out.println("Unknown category");
                fixedCharge = 0;
                break;
        }

        
        double surcharge = 0;

        if ((category == 'S' || category == 'F') && summer) {

            if (units > 500) {
                surcharge = 150;
            }
        }

       
        double totalBill = energyCharge + fixedCharge + surcharge;

       
        double finalBill = paidWithinDue
                         ? totalBill * 0.95
                         : totalBill;

        
        System.out.println("\n========== ELECTRICITY BILL ==========");
        System.out.println("Consumer Name  : " + consumerName);
        System.out.println("Units Consumed : " + units);
        System.out.println("Category       : " + category);
        System.out.println("Energy Charge  : Rs. " + energyCharge);
        System.out.println("Fixed Charge   : Rs. " + fixedCharge);
        System.out.println("Surcharge      : Rs. " + surcharge);
        System.out.println("Total Bill     : Rs. " + totalBill);
        System.out.println("Discount       : Rs. " + (totalBill - finalBill));
        System.out.println("Final Bill     : Rs. " + finalBill);
        System.out.println("======================================");

    }
}

/*
EXPECTED OUTPUTS:

1. 80 Units (H, On Time)

Consumer Name  : Naitik Patel
Units Consumed : 80
Category       : H
Energy Charge  : Rs. 240.0
Fixed Charge   : Rs. 30.0
Surcharge      : Rs. 0.0
Total Bill     : Rs. 270.0
Discount       : Rs. 13.5
Final Bill     : Rs. 256.5


2. 180 Units (S, Summer, Late)

Consumer Name  : Naitik Patel
Units Consumed : 180
Category       : S
Energy Charge  : Rs. 668.0
Fixed Charge   : Rs. 90.0
Surcharge      : Rs. 0.0
Total Bill     : Rs. 758.0
Discount       : Rs. 0.0
Final Bill     : Rs. 758.0


3. 600 Units (F, Summer, On Time)

Consumer Name  : Naitik Patel
Units Consumed : 600
Category       : F
Energy Charge  : Rs. 3370.0
Fixed Charge   : Rs. 250.0
Surcharge      : Rs. 150.0
Total Bill     : Rs. 3770.0
Discount       : Rs. 188.5
Final Bill     : Rs. 3581.5


4. 100 Units (X, On Time)

Unknown category

Consumer Name  : Naitik Patel
Units Consumed : 100
Category       : X
Energy Charge  : Rs. 300.0
Fixed Charge   : Rs. 0.0
Surcharge      : Rs. 0.0
Total Bill     : Rs. 300.0
Discount       : Rs. 15.0
Final Bill     : Rs. 285.0

*/