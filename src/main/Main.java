package main;

import java.util.Scanner;

import exception.PatientNotFoundException;
import model.Doctor;
import model.Patient;
import service.AppointmentOperations;
import service.DoctorOperations;
import service.PatientOperations;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		PatientOperations patientOps = new PatientOperations();
		DoctorOperations drOps = new DoctorOperations();
		AppointmentOperations appointmentOps = new AppointmentOperations();
		System.out.println("Application Started");
		boolean power = true;

		while (power) {
			System.out.println("\n--- Hospital Appointment Management System ---");
			System.out.println("1. Patient Registration");
			System.out.println("2. Display All Patients");
			System.out.println("3. Search Patient by ID");
			System.out.println("4. Display All Doctors");
			System.out.println("5. Search Doctor by ID");
			System.out.println("6. Search Doctor by Specialization");
			System.out.println("7. Book Appointment");
			System.out.println("8. View All Appointments");
			System.out.println("9. Cancel Appointment");
			System.out.print("Enter your choice: ");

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
				System.out.println("Display Patients");
				patientOps.displayPatient();
				break;

			case 3:
				System.out.print("Enter Patient ID for Search: ");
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
				System.out.print("Enter Doctor ID: ");
				int drSearchId = sc.nextInt();
				sc.nextLine();
				drOps.searchByDrId(drSearchId);
				break;

			case 6:
				sc.nextLine();
				System.out.print("Enter Doctor Specialization: ");
				String specialization = sc.nextLine();
				drOps.searchBySpecialization(specialization);
				break;

			case 7:
				System.out.println("Book Appointment");
				System.out.print("Enter Patient ID: ");
				int pId = sc.nextInt();

				try {
					Patient patient = patientOps.searchPatientById(pId);

					System.out.print("Enter Doctor ID: ");
					int dId = sc.nextInt();
					sc.nextLine(); // Clear leftover newline

					Doctor doctor = drOps.searchByDrId(dId);
					if (doctor == null) {
						break;
					}

					System.out.print("Enter Appointment Date (e.g., 15-12-2026): ");
					String date = sc.nextLine();

					System.out.print("Enter Time Slot (e.g., 10:00 AM): ");
					String timeSlot = sc.nextLine();

					appointmentOps.bookAppointment(patient, doctor, date, timeSlot);
				} catch (PatientNotFoundException e) {
					System.out.println(e.getMessage());
				}
				break;

			case 8:
				System.out.println("All Appointments");
				appointmentOps.viewAllAppointments();
				break;

			case 9:
				System.out.print("Enter Appointment ID to Cancel: ");
				int cancelId = sc.nextInt();
				appointmentOps.cancelAppointment(cancelId);
				break;

			default:
				System.out.println("Invalid option");
			}

			System.out.print("\nEnter 0 to End the Application or 1 to Continue: ");
			int nextop = sc.nextInt();
			if (nextop == 0) {
				power = false;
			}
		}
		sc.close();
	}

	private static int validateAge(Scanner sc) {
		while (true) {
			int age = sc.nextInt();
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