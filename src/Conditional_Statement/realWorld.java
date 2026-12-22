package Conditional_Statement;

public class realWorld {
    public static void withdrawalEligigbility(int pin,int amount,int balance){
        if (pin != 1234){
            System.out.println("Invalid pin");
            return;
        }else{
            if (amount > 0){
                if(amount <= balance){
                    System.out.println("amount is debited"+amount);
                    balance = balance - amount;
                    System.out.println("Remaining balance is"+balance);
                }else {
                    System.out.println("Balance is ensufficient");
                }
            }else{
                System.out.println("Balance is insufficient");
            }
        }
    }

    public static void checkShoppingDiscount(double bill) {
        double discount = 0;

        if (bill < 0) {
            System.out.println("Invalid Bill Amount");
            return;
        }
        else if (bill < 1000)
            discount = 0;
        else if (bill < 5000)
            discount = 5;
        else if (bill < 10000)
            discount = 10;
        else
            discount = 15;

        double discountAmount = bill * discount / 100;
        double finalBill = bill - discountAmount;

        System.out.println("Discount: " + discount + "%");
        System.out.println("Final Bill: Rs." + finalBill);
    }

    public static void checkMovieTicketPrice(int age) {
        if (age < 0)
            System.out.println("Invalid Age");
        else if (age < 5)
            System.out.println("Ticket is Free");
        else if (age <= 12)
            System.out.println("Ticket Price: Rs.100");
        else if (age <= 59)
            System.out.println("Ticket Price: Rs.200");
        else
            System.out.println("Ticket Price: Rs.120");
    }

    public static void calculateParkingFee(int hours) {
        if (hours <= 0)
            System.out.println("Invalid Parking Hours");
        else if (hours <= 2)
            System.out.println("Parking Fee: Rs.30");
        else if (hours <= 5)
            System.out.println("Parking Fee: Rs.60");
        else
            System.out.println("Parking Fee: Rs.100");
    }

    public static void checkEmployeePerformance(int score) {
        if (score < 0 || score > 100)
            System.out.println("Invalid Performance Score");
        else if (score >= 90)
            System.out.println("Excellent");
        else if (score >= 75)
            System.out.println("Very Good");
        else if (score >= 60)
            System.out.println("Good");
        else if (score >= 40)
            System.out.println("Average");
        else
            System.out.println("Needs Improvement");
    }

    public static void main(){
        // 16. ATM Withdrawal Eligibility
        System.out.println("\n--- ATM Withdrawal ---");
        withdrawalEligigbility(1234, 2000, 5000);  // Valid withdrawal
        withdrawalEligigbility(1111, 2000, 5000);  // Invalid PIN
        withdrawalEligigbility(1234, 6000, 5000);  // Insufficient balance
        withdrawalEligigbility(1234, 5000, 5000);  // Exact balance
        withdrawalEligigbility(1234, 0, 5000);     // Zero withdrawal
        withdrawalEligigbility(1234, -500, 5000);  // Negative withdrawal

        // 17. Online Shopping Discount
        System.out.println("\n--- Shopping Discount ---");
        checkShoppingDiscount(500);       // No discount
        checkShoppingDiscount(1000);      // 5% discount
        checkShoppingDiscount(4999);      // 5% discount
        checkShoppingDiscount(5000);      // 10% discount
        checkShoppingDiscount(9999);      // 10% discount
        checkShoppingDiscount(10000);     // 15% discount
        checkShoppingDiscount(15000);     // 15% discount
        checkShoppingDiscount(-100);      // Invalid bill

        // 18. Movie Ticket Pricing
        System.out.println("\n--- Movie Ticket Pricing ---");
        checkMovieTicketPrice(0);         // Free
        checkMovieTicketPrice(4);         // Free
        checkMovieTicketPrice(5);         // Rs.100
        checkMovieTicketPrice(12);        // Rs.100
        checkMovieTicketPrice(13);        // Rs.200
        checkMovieTicketPrice(59);        // Rs.200
        checkMovieTicketPrice(60);        // Rs.120
        checkMovieTicketPrice(75);        // Rs.120
        checkMovieTicketPrice(-2);        // Invalid age

        // 19. Parking Fee Calculator
        System.out.println("\n--- Parking Fee ---");
        calculateParkingFee(1);           // Rs.30
        calculateParkingFee(2);           // Rs.30
        calculateParkingFee(3);           // Rs.60
        calculateParkingFee(5);           // Rs.60
        calculateParkingFee(6);           // Rs.100
        calculateParkingFee(10);          // Rs.100
        calculateParkingFee(0);           // Invalid hours
        calculateParkingFee(-3);          // Invalid hours

        // 20. Employee Performance Evaluation
        System.out.println("\n--- Employee Performance ---");
        checkEmployeePerformance(100);    // Excellent
        checkEmployeePerformance(90);     // Excellent
        checkEmployeePerformance(89);     // Very Good
        checkEmployeePerformance(75);     // Very Good
        checkEmployeePerformance(74);     // Good
        checkEmployeePerformance(60);     // Good
        checkEmployeePerformance(59);     // Average
        checkEmployeePerformance(40);     // Average
        checkEmployeePerformance(39);     // Needs Improvement
        checkEmployeePerformance(0);      // Needs Improvement
        checkEmployeePerformance(-5);     // Invalid score
        checkEmployeePerformance(105);    // Invalid score
    }
}
