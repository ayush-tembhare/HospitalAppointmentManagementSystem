package main;

import java.util.Scanner;

import exception.PatientNotFoundException;
import service.DoctorOperations;
import service.PatientOperations;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		PatientOperations patientOps = new PatientOperations();
		DoctorOperations drOps = new DoctorOperations();
		System.out.println("Application Started");
		boolean power = true;
		while (power == true) {
			System.out.println("Enter 1 for Patient Registration");
			System.out.println("Enter 2 for Patient Display Patient ");
			System.out.println("Enter 3 for Searcch Patient");
			System.out.println("Enter 4 for Display All Doctors");
			System.out.println("Enter 5 for Search Doctors ID");
			System.out.println("Enter 6 for Search Doctors Specialization");

			int ops = sc.nextInt();

			switch (ops) {

			case 1:
				System.out.println("Patient Registration");

				sc.nextLine();

				System.out.print("Enter Name: ");
				String name = sc.nextLine();

				System.out.print("Enter Age: ");
				int age = validateAge(sc);
				sc.nextLine();

				System.out.print("Enter Gender: ");
				String gender = sc.nextLine();

				long mobileNumber = validateNum(sc);

				System.out.print("Enter Email ID: ");
				String emailID = sc.nextLine();

				System.out.print("Enter Address: ");
				String address = sc.nextLine();

				patientOps.registerNewPatient(name, age, gender, mobileNumber, emailID, address);
				break;

			case 2:
				System.out.println("Display Patient");
				patientOps.displayPatient();
				break;

			case 3:
				System.out.println("Enter Patient ID for Search");
				int searchId = sc.nextInt();
				try {
					patientOps.searchPatientById(searchId);
				} catch (PatientNotFoundException e) {
					System.out.println(e.getMessage());
				}
				break;

			case 4:
				System.out.println("All Doctors");
				drOps.displayAllDoctors();
				break;
			case 5:
				System.out.println("Enter dr ID");
				int drsearchId = sc.nextInt();
				sc.nextLine();
				drOps.searchByDrId(drsearchId);
				break;
			case 6:
				sc.nextLine();
				System.out.println("Enter dr Specialization");
				String Specialization = sc.nextLine();
				drOps.searchBySpecialization(Specialization);
				break;
			default:
				System.out.println("Invalid option");
			}

			System.out.println("Enter 0  for End the Application else 1 for continue ");
			int nextop = sc.nextInt();
			if (nextop == 0) {
				power = false;
			} else {
				continue;
			}

		}
		sc.close();
	}

	private static int validateAge(Scanner sc) {
		while (true) {
			int age = sc.nextInt();
			// sc.nextLine(); // Clears the leftover newline

			if (age > 0 && age <= 120) {
				return age;
			} else {
				System.out.println("Please enter a valid age between 1 and 120.");
			}
		}
	}

	public static long validateNum(Scanner sc) {
		while (true) {
			System.out.print("Enter Mobile Number (with +91): ");
			String mobileNum = sc.nextLine();

			if (mobileNum.length() == 13 && mobileNum.startsWith("+91")) {
				try {
					return Long.parseLong(mobileNum);
				} catch (NumberFormatException e) {
					System.out.println("Mobile number must contain only digits after +91.");
				}
			} else {
				System.out.println("Please enter a valid 13-character Mobile Number starting with +91.");
			}
		}
	}

}
