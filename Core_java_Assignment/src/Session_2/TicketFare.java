package Session_2;

public class TicketFare {

    public static void main(String[] args) {

        
        String passengerName = "Rahul Patel";
        int age = 62;
        int distance = 340;
        double farePerKm = 1.45;
        boolean seniorCitizen = true;

       
        boolean eligible = (age >= 60) && (seniorCitizen == true);

       
        double baseFare = distance * farePerKm;

      
        double discount = eligible ? baseFare * 0.40 : 0.0;

        double finalBaseFare = baseFare - discount;

       
        double reservationCharge = 40.0;

      
        double superfastCharge = (distance > 300) ? 30.0 : 0.0;

        
        double totalBeforeGST = finalBaseFare
                + reservationCharge
                + superfastCharge;

        double gst = totalBeforeGST * 0.05;

       
        double finalFare = totalBeforeGST + gst;

        
        int fareWithoutPaise = (int) finalFare;

        int roundedFare = (int) Math.round(finalFare);

       
        System.out.println("========== RAILWAY TICKET ==========");

        System.out.println("Passenger Name: " + passengerName);
        System.out.println("Age: " + age);
        System.out.println("Distance: " + distance + " km");
        System.out.println("Fare Per KM: Rs. " + farePerKm);
        System.out.println("Senior Citizen: " + seniorCitizen);
        System.out.println("Eligible for Concession: " + eligible);

        System.out.println("\n========== FARE DETAILS ==========");

        System.out.printf("Base Fare: Rs. %.2f%n", baseFare);
        System.out.printf("Senior Discount: Rs. %.2f%n", discount);
        System.out.printf("Fare After Discount: Rs. %.2f%n", finalBaseFare);
        System.out.printf("Reservation Charge: Rs. %.2f%n", reservationCharge);
        System.out.printf("Superfast Charge: Rs. %.2f%n", superfastCharge);
        System.out.printf("GST (5%%): Rs. %.2f%n", gst);

        System.out.println("-----------------------------------");

        System.out.printf("Final Fare: Rs. %.2f%n", finalFare);

        System.out.println("Fare Using (int) Cast: Rs. " + fareWithoutPaise);
        System.out.println("Fare Using Math.round(): Rs. " + roundedFare);

        System.out.println("===================================");
    }
}

/*
TEST CASE 1:
Distance = 340 km
Age = 62
Senior Citizen = true

Final Fare: Rs. 384.09
Fare Using (int) Cast: Rs. 384
Fare Using Math.round(): Rs. 384


TEST CASE 2:
Distance = 120 km
Age = 45
Senior Citizen = false

Final Fare: Rs. 224.70
Fare Using (int) Cast: Rs. 224
Fare Using Math.round(): Rs. 225


TEST CASE 3:
Distance = 560 km
Age = 45
Senior Citizen = false

Final Fare: Rs. 926.10
Fare Using (int) Cast: Rs. 926
Fare Using Math.round(): Rs. 926
*/