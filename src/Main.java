import static Conditional_Statement.Solution.*;
import static Conditional_Statement.SolutionIntermidiate.*;
import static File_handling.emplyeeManagementSystem.*;

void main() {
//    System.out.print("Hello World!\n");
//// for Begineer
//    // 1. Check Positive, Negative or Zero
//    checkNumber(10);
//    checkNumber(-5);
//    checkNumber(0);
//
//    // 2. Check Even or Odd
//    EvenorOdd(10);
//    EvenorOdd(7);
//    EvenorOdd(0);
//    EvenorOdd(-3);
//
//    // 3. Find Greater Number
//    greater(20, 10);
//    greater(10, 30);
//    greater(15, 15);
//
//    // 4. Check Voting Eligibility
//    CheckVotingEligibilty(18);
//    CheckVotingEligibilty(25);
//    CheckVotingEligibilty(16);
//
//    // 5. Check Pass or Fail
//    CheckPassorFail(40);
//    CheckPassorFail(85);
//    CheckPassorFail(35);
//
//    // 6. Check Leap Year
//    CheckLeapYear(2000);
//    CheckLeapYear(2024);
//    CheckLeapYear(1900);
//    CheckLeapYear(2023);
//
//
//
////    for intermidiate
//    // 1. Find Greatest Number
//    System.out.println("\n--- Find Greatest Number ---");
//    FindGreatest(10, 20, 30);
//    FindGreatest(50, 20, 10);
//    FindGreatest(10, 50, 30);
//    FindGreatest(20, 20, 20);
//    FindGreatest(-10, -5, -20);
//
//    // 2. Check Grade
//    System.out.println("\n--- Check Grade ---");
//    checkGrade(95);
//    checkGrade(85);
//    checkGrade(84);
//    checkGrade(70);
//    checkGrade(69);
//    checkGrade(60);
//    checkGrade(59);
//    checkGrade(0);
//    checkGrade(100);
//
//    // 3. Check Vowel or Consonant
//    System.out.println("\n--- Check Character ---");
//    checkCharacte('A');
//    checkCharacte('e');
//    checkCharacte('I');
//    checkCharacte('B');
//    checkCharacte('z');
//    checkCharacte('1');
//    checkCharacte('@');
//
//    // 4. Check Divisibility by 5 and 11
//    System.out.println("\n--- Check Divisibility ---");
//    checkNumberDivisiblebyBoth5_11(55);
//    checkNumberDivisiblebyBoth5_11(110);
//    checkNumberDivisiblebyBoth5_11(25);
//    checkNumberDivisiblebyBoth5_11(121);
//    checkNumberDivisiblebyBoth5_11(0);
//    checkNumberDivisiblebyBoth5_11(-55);
//
//    // 5. Check Loan Eligibility
//    System.out.println("\n--- Check Loan Eligibility ---");
//    checkEligibiltyofLoan(25, 50000);
//    checkEligibiltyofLoan(22, 40000);
//    checkEligibiltyofLoan(21, 50000);
//    checkEligibiltyofLoan(25, 30000);
//    checkEligibiltyofLoan(18, 20000);
//
//    // 6. Check Days in Month
//    System.out.println("\n--- Check Days in Month ---");
//    checkDaysInMonth(1);
//    checkDaysInMonth(2);
//    checkDaysInMonth(4);
//    checkDaysInMonth(12);
//    checkDaysInMonth(0);
//    checkDaysInMonth(13);
//
//    // 7. Check Electricity Consumption
//    System.out.println("\n--- Check Electricity Consumption ---");
//    checkElectricityConsumption(0);
//    checkElectricityConsumption(100);
//    checkElectricityConsumption(101);
//    checkElectricityConsumption(300);
//    checkElectricityConsumption(301);
//    checkElectricityConsumption(500);
//    checkElectricityConsumption(501);
//    checkElectricityConsumption(-10);
//
//    // 8. Validate Login
//    System.out.println("\n--- Validate Login ---");
//    validateLogin("admin", "admin123");
//    validateLogin("admin", "wrong123");
//    validateLogin("user", "admin123");
//    validateLogin("ADMIN", "admin123");
//    validateLogin("", "");
//
//    // 9. Calculator
//    System.out.println("\n--- Calculator ---");
//    calculator();
//
//
//
//
//
//    addEmplyee();
//    readEmplyee();

    Scanner sc = new Scanner(System.in);

    while (true) {

        System.out.println("\n===== Employee Management System =====");
        System.out.println("1. Add Employee");
        System.out.println("2. Read All Employees");
        System.out.println("3. Search Employee By ID");
        System.out.println("4. Update Employee By ID");
        System.out.println("5. Delete Employee By ID");
        System.out.println("6. Delete All Employees");
        System.out.println("7. Exit");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                addEmplyee();
                break;

            case 2:
                readEmplyee();
                break;

            case 3:
                System.out.print("Enter Employee ID: ");
                int searchId = sc.nextInt();

                searchEmployeeById(searchId);
                break;

            case 4:
                System.out.print("Enter Employee ID to Update: ");
                int updateId = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter New Name: ");
                String name = sc.nextLine();

                System.out.print("Enter New Surname: ");
                String surname = sc.nextLine();

                System.out.print("Enter New Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Gender: ");
                String gender = sc.nextLine();

                System.out.print("Enter New Address: ");
                String address = sc.nextLine();

                System.out.print("Enter New Phone Number: ");
                String phoneNumber = sc.nextLine();

                System.out.print("Enter New Email: ");
                String email = sc.nextLine();

                updateEmployeeById(
                        updateId,
                        name,
                        surname,
                        age,
                        gender,
                        address,
                        phoneNumber,
                        email
                );
                break;

            case 5:
                System.out.print("Enter Employee ID to Delete: ");
                int deleteId = sc.nextInt();

                deleteEmployeeById(deleteId);
                break;

            case 6:
                System.out.print("Are you sure? (yes/no): ");
                String confirm = sc.next();
                if (confirm.equalsIgnoreCase("yes")) {
                    deleteAllEmployee();
                } else {
                    System.out.println("Deletion Cancelled");
                }
                break;

            case 7:
                System.out.println("Thank you for using Employee Management System!");
                sc.close();
                return;

            default:
                System.out.println("Invalid Choice");
        }
    }

}
