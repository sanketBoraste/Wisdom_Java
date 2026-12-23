package File_handling;

import java.io.*;
import java.util.Scanner;

public class emplyeeManagementSystem {
    public static void addEmplyee() {
        try (BufferedWriter writer = new BufferedWriter(
                             new FileWriter("Employee.txt", true));
             Scanner scanner =
                     new Scanner(System.in)) {

            System.out.print("Enter ID: ");
            int id = scanner.nextInt();
            System.out.print("Enter Name: ");
            String name = scanner.next();
            System.out.print("Enter Surname: ");
            String surname = scanner.next();
            System.out.print("Enter Age: ");
            int age = scanner.nextInt();
            System.out.print("Enter Gender: ");
            String gender = scanner.next();
            System.out.print("Enter Address: ");
            String address = scanner.next();
            System.out.print("Enter Phone Number: ");
            String phoneNumber = scanner.next();
            System.out.print("Enter Email: ");
            String email = scanner.next();

            writer.write("Id: " + id + " Name: " + name + " " + surname + " Age: " + age +
                    " Gender: " + gender + "Address" + address + "phone number: " + phoneNumber +
                    " email: " + email );

            writer.newLine();
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void readEmplyee() {
        try (BufferedReader reader = new BufferedReader(
                new FileReader("Employee.txt"))) {
            int character;
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void deleteAllEmployee() {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("Employee.txt", false))) {

            System.out.println("All Employees Deleted Successfully");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void searchEmployeeById(int id) {
        boolean found = false;
        try (BufferedReader reader = new BufferedReader(
                new FileReader("Employee.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Id: " + id + " ")) {
                    System.out.println("Employee Found!");
                    System.out.println(line);
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Employee Not Found");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void deleteEmployeeById(int id) {
        File original = new File("Employee.txt");
        File temp = new File("Temp.txt");
        boolean found = false;
        try (BufferedReader reader = new BufferedReader(new FileReader(original));
                BufferedWriter writer = new BufferedWriter(new FileWriter(temp))) {
            String line;
            while ((line = reader.readLine()) != null) {

                if (line.startsWith("Id: " + id + " ")) {
                    found = true;
                } else {
                    writer.write(line);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
        if (found) {
            try {
                java.nio.file.Files.move(
                        temp.toPath(),
                        original.toPath(),
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING
                );
                System.out.println("Employee Deleted Successfully");
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            temp.delete();
            System.out.println("Employee ID Not Found");
        }
    }

    public static void updateEmployeeById(
            int id,
            String name,
            String surname,
            int age,
            String gender,
            String address,
            String phoneNumber,
            String email) {
        File original = new File("Employee.txt");
        File temp = new File("Temp.txt");
        boolean found = false;
        try (BufferedReader reader = new BufferedReader(new FileReader(original));
                BufferedWriter writer = new BufferedWriter(new FileWriter(temp))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Id: " + id + " ")) {
                    writer.write(
                            "Id: " + id +
                                    " Name: " + name + " " + surname +
                                    " Age: " + age +
                                    " Gender: " + gender +
                                    " Address: " + address +
                                    " Phone Number: " + phoneNumber +
                                    " Email: " + email
                    );
                    writer.newLine();
                    found = true;

                } else {
                    writer.write(line);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }
        if (found) {
            try {
                java.nio.file.Files.move(
                        temp.toPath(),
                        original.toPath(),
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING
                );

                System.out.println("Employee Updated Successfully");

            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            temp.delete();
            System.out.println("Employee ID Not Found");
        }
    }
}
