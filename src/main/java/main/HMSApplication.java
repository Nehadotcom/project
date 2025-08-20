package main;

import pojo.Patient;
import service.HospitalService;

import java.util.Scanner;

public class HMSApplication {
    public static void main(String[] args) {
        HospitalService service = new HospitalService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patient By ID");
            System.out.println("3. View All Patients");
            System.out.println("4. Update Patient");
            System.out.println("5. Delete Patient");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter Gender (Male/Female/Other): ");
                    sc.nextLine();
                    String gender = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    service.addPatient(new Patient(0, name, age, gender, phone));
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    System.out.println(service.getPatient(id));
                    break;

                case 3:
                    service.getAllPatients().forEach(System.out::println);
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Age: ");
                    int newAge = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Gender: ");
                    String newGender = sc.nextLine();
                    System.out.print("Enter New Phone: ");
                    String newPhone = sc.nextLine();

                    service.updatePatient(new Patient(updateId, newName, newAge, newGender, newPhone));
                    break;

                case 5:
                    System.out.print("Enter Patient ID: ");
                    int deleteId = sc.nextInt();
                    service.deletePatient(deleteId);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

