package main;

import java.util.Scanner;

import patient.PatientOperations;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Start for Start the Application");
		boolean power = true;
		while (power == true) {
			System.out.println("Enter 1 for Patient Registration");
			System.out.println("Enter 2 for Patient Display Patient ");
			System.out.println("Enter 3 for Searcch Patient");
			System.out.println("Enter 4 for Validate mobile num & age  ");

			int ops = sc.nextInt();
			PatientOperations patientOps = new PatientOperations();
			switch (ops) {

			case 1:
				System.out.println("Patient Registration");

				sc.nextLine();

				System.out.print("Enter Name: ");
				String name = sc.nextLine();

				System.out.print("Enter Age: ");
				int age = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter Gender: ");
				String gender = sc.nextLine();

				System.out.print("Enter Mobile Number: ");
				long mobileNumber = sc.nextLong();
				sc.nextLine();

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
				System.out.println("Search Patient");
				break;

			case 4:
				System.out.println("Validate mobile num & age");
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

}
