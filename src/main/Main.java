package main;

import java.util.Scanner;

import exception.PatientNotFoundException;
import exception.SlotNotAvailableException;
import model.Appointment;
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

		boolean running = true;

		while (running) {
			System.out.println("\n=========================================");
			System.out.println("           CITY CARE HOSPITAL            ");
			System.out.println("  Hospital Appointment Management System ");
			System.out.println("=========================================");
			System.out.println("1.  Patient Registration");
			System.out.println("2.  View All Patients");
			System.out.println("3.  Search Patient");
			System.out.println("4.  View All Doctors");
			System.out.println("5.  Search Doctor by Specialization");
			System.out.println("6.  Book Appointment");
			System.out.println("7.  View Appointment Details");
			System.out.println("8.  Cancel Appointment");
			System.out.println("9.  Reschedule Appointment");
			System.out.println("10. Generate Appointment Receipt");
			System.out.println("11. Exit");
			System.out.print("Enter your choice: ");

			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				System.out.println("\n--- Patient Registration ---");
				sc.nextLine();

				System.out.print("Enter Name: ");
				String name = sc.nextLine().trim();

				System.out.print("Enter Age: ");
				int age = validateAge(sc);
				sc.nextLine();

				System.out.print("Enter Gender: ");
				String gender = sc.nextLine().trim();

				long mobileNumber = validateNum(sc);

				System.out.print("Enter Email ID: ");
				String emailID = sc.nextLine().trim();

				System.out.print("Enter Address: ");
				String address = sc.nextLine().trim();

				patientOps.registerNewPatient(name, age, gender, mobileNumber, emailID, address);
				break;

			case 2:
				System.out.println("\n--- All Registered Patients ---");
				patientOps.displayPatient();
				break;

			case 3:
				System.out.print("\nEnter Patient ID to Search: ");
				int searchId = sc.nextInt();
				try {
					patientOps.searchPatientById(searchId);
				} catch (PatientNotFoundException e) {
					System.out.println(e.getMessage());
				}
				break;

			case 4:
				System.out.println("\n--- All Doctors ---");
				drOps.displayAllDoctors();
				break;

			case 5:
				sc.nextLine();
				System.out.print("\nEnter Doctor Specialization: ");
				String specialization = sc.nextLine().trim();
				drOps.searchBySpecialization(specialization);
				break;

			case 6:
				System.out.println("\n--- Book Appointment ---");
				System.out.print("Enter Patient ID: ");
				int pId = sc.nextInt();

				try {
					Patient patient = patientOps.searchPatientById(pId);

					System.out.println("\nAvailable Doctors:");
					drOps.displayAllDoctors();

					System.out.print("Enter Doctor ID: ");
					int dId = sc.nextInt();
					sc.nextLine();

					Doctor doctor = drOps.searchByDrId(dId);
					if (doctor == null) {
						break;
					}

					System.out.print("Enter Appointment Date (e.g., 15-12-2026): ");
					String date = sc.nextLine().trim();

					System.out.print("Enter Time Slot (e.g., 10:30 AM): ");
					String timeSlot = sc.nextLine().trim();

					System.out.print("Enter Reason for Visit: ");
					String reason = sc.nextLine().trim();

					appointmentOps.bookAppointment(patient, doctor, date, timeSlot, reason);
				} catch (PatientNotFoundException | SlotNotAvailableException e) {
					System.out.println(e.getMessage());
				}
				break;

			case 7:
				System.out.println("\n--- View Appointment Details ---");
				System.out.println("1. Search by Appointment ID");
				System.out.println("2. View by Patient ID");
				System.out.println("3. View by Doctor ID");
				System.out.println("4. View Upcoming Appointments");
				System.out.println("5. View All Appointments");
				System.out.print("Enter sub-option: ");
				int viewChoice = sc.nextInt();

				switch (viewChoice) {
				case 1:
					System.out.print("Enter Appointment ID (numeric, e.g., 1000): ");
					int appId = sc.nextInt();
					appointmentOps.searchAppointmentById(appId);
					break;
				case 2:
					System.out.print("Enter Patient ID: ");
					int patId = sc.nextInt();
					appointmentOps.viewAppointmentsByPatient(patId);
					break;
				case 3:
					System.out.print("Enter Doctor ID: ");
					int docId = sc.nextInt();
					appointmentOps.viewAppointmentsByDoctor(docId);
					break;
				case 4:
					appointmentOps.viewUpcomingAppointments();
					break;
				case 5:
					appointmentOps.viewAllAppointments();
					break;
				default:
					System.out.println("Invalid sub-option.");
				}
				break;

			case 8:
				System.out.println("\n--- Cancel Appointment ---");
				System.out.print("Enter Appointment ID to Cancel (numeric, e.g., 1000): ");
				int cancelId = sc.nextInt();
				sc.nextLine();

				Appointment toCancel = appointmentOps.searchAppointmentById(cancelId);
				if (toCancel != null) {
					System.out.print("Are you sure you want to cancel this appointment? (Y/N): ");
					String confirm = sc.nextLine().trim();
					if (confirm.equalsIgnoreCase("Y")) {
						appointmentOps.cancelAppointment(cancelId);
					} else {
						System.out.println("Cancellation aborted.");
					}
				}
				break;

			case 9:
				System.out.println("\n--- Reschedule Appointment ---");
				System.out.print("Enter Appointment ID to Reschedule (numeric, e.g., 1000): ");
				int rescheduleId = sc.nextInt();
				sc.nextLine();

				Appointment toReschedule = appointmentOps.searchAppointmentById(rescheduleId);
				if (toReschedule != null) {
					System.out.print("Enter New Appointment Date (e.g., 16-12-2026): ");
					String newDate = sc.nextLine().trim();

					System.out.print("Enter New Time Slot (e.g., 11:00 AM): ");
					String newTimeSlot = sc.nextLine().trim();

					try {
						appointmentOps.rescheduleAppointment(rescheduleId, newDate, newTimeSlot);
					} catch (SlotNotAvailableException e) {
						System.out.println(e.getMessage());
					}
				}
				break;

			case 10:
				System.out.println("\n--- Generate Appointment Receipt ---");
				System.out.print("Enter Appointment ID (numeric, e.g., 1000): ");
				int receiptId = sc.nextInt();
				appointmentOps.generateReceipt(receiptId);
				break;

			case 11:
				System.out.println("Thank you for using City Care Hospital Management System. Goodbye!");
				running = false;
				break;

			default:
				System.out.println("Invalid choice. Please enter a number between 1 and 11.");
			}
			if (running) {
				System.out.print("\nEnter 0 to End the Application or 1 to Continue: ");
				int nextOp = sc.nextInt();
				if (nextOp == 0) {
					System.out.println("Thank you for using City Care Hospital Management System. Goodbye!");
					running = false;
				}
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
				System.out.print("Please enter a valid age between 1 and 120: ");
			}
		}
	}

	public static long validateNum(Scanner sc) {
		while (true) {
			System.out.print("Enter Mobile Number (with +91): ");
			String mobileNum = sc.nextLine().trim();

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